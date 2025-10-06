package com.example.ghostnetfishing.controller;


import com.example.ghostnetfishing.dto.UserLoginDTO;
import com.example.ghostnetfishing.dto.UserRegisterDTO;
import com.example.ghostnetfishing.dto.UserResponseDTO;
import com.example.ghostnetfishing.entities.User;
import com.example.ghostnetfishing.repositories.UserRepository;
import com.example.ghostnetfishing.service.UserService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@SessionAttributes("currentUser")
@RequestMapping("/user")
public class UserController {
    private final UserService userService;

    public UserController(final UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/register")
    public String GoToUserRegister(Model model) {
        model.addAttribute("pageTitle", "Registrieren");
        model.addAttribute("userRegisterDTO", new UserRegisterDTO());
        return "user/register";
    }

    @PostMapping("/register")
    public String registerUser(@Valid @ModelAttribute("userRegisterDTO") UserRegisterDTO dto, BindingResult bindingResult, RedirectAttributes redirectAttributes, Model model) {

        //TODO: bindingResult zentral ablegen in helper?
        if (bindingResult.hasErrors()) {
            List<String> errorMessages = bindingResult.getAllErrors().stream()
                    .map(ObjectError::getDefaultMessage)
                    .toList();

            model.addAttribute("errorMessage", errorMessages);
            return "user/register";
        }

        try {
            userService.createNewUser(dto);
            redirectAttributes.addFlashAttribute("successMessage", "Registrierung erfolgreich");
            //Redirect um Request zu leeren
            return "redirect:/user/register";
        }
        catch (ResponseStatusException e) {
            model.addAttribute("errorMessage", e.getReason());
            return "user/register";
        }
    }

    @GetMapping("/login")
    public String goToUserLogin(Model model) {
        model.addAttribute("pageTitle", "Login");
        model.addAttribute("userLoginDTO", new UserLoginDTO());
        return "user/login";
    }

    @PostMapping("/login")
    public String loginUser(
            @Valid @ModelAttribute("userLoginDTO") UserLoginDTO dto,
            BindingResult bindingResult,
            Model model) {

        //TODO: bindingResult zentral ablegen in helper?
        if (bindingResult.hasErrors()) {
            List<String> errorMessages = bindingResult.getAllErrors().stream()
                    .map(ObjectError::getDefaultMessage)
                    .toList();

            model.addAttribute("errorMessage", errorMessages);
            return "user/login";
        }

        try {
            User loggedInUser = userService.loginUser(dto);

            UserResponseDTO response = new UserResponseDTO(
                    loggedInUser.getId(),
                    loggedInUser.getFirstName(),
                    loggedInUser.getLastName(),
                    loggedInUser.getEmail(),
                    loggedInUser.getPhoneNumber()
            );

            model.addAttribute("currentUser", response);
            return "redirect:/"; // Weiterleitung zur Startseite
        } catch (ResponseStatusException e) {
            model.addAttribute("errorMessage", e.getReason());
            return "/user/login"; // zurück zum Login-Formular mit Fehlermeldung
        }
    }

    @PostMapping("/logout")
    public String logout(SessionStatus status, HttpSession session) {
        status.setComplete();   // löscht nur die @SessionAttributes
        session.invalidate();   // killt den Rest der Session
        return "redirect:/";
    }
}
