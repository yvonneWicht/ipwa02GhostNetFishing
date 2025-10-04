package com.example.ghostnetfishing.controller;


import com.example.ghostnetfishing.dto.UserLoginDTO;
import com.example.ghostnetfishing.dto.UserRegisterDTO;
import com.example.ghostnetfishing.dto.UserResponseDTO;
import com.example.ghostnetfishing.entities.User;
import com.example.ghostnetfishing.repositories.UserRepository;
import com.example.ghostnetfishing.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@SessionAttributes("currentUser")
@RequestMapping("/user")
public class UserController {
    private final UserService userService;
    private final UserRepository userRepository;

    public UserController(final UserService userService, final UserRepository userRepository) {
        this.userService = userService;
        this.userRepository = userRepository;
    }

    @GetMapping("/register")
    public String GoToUserRegister(Model model) {
        model.addAttribute("pageTitle", "Registrieren");
        model.addAttribute("userRegisterDTO", new UserRegisterDTO());
        return "user/register";
    }

    @PostMapping("/register")
    public String registerUser(@ModelAttribute("userRegisterDTO") UserRegisterDTO dto, RedirectAttributes redirectAttributes, Model model) {
        //TODO: Aufbau prüfen bzw. Vereinheitlichen
        try {
            userService.createNewUser(dto);
            redirectAttributes.addFlashAttribute("successMessage", "Registrierung erfolgreich");
            //Redirect um Request zu leeren
            return "redirect:/user/register";
        } catch (ResponseStatusException e) {
            model.addAttribute("errorMessage", e.getReason());
            //kein Redirect damit eingegebene Werte bestehen bleiben
            return "/user/register";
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
            @ModelAttribute("userLoginDTO") UserLoginDTO dto,
            Model model) {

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


    @GetMapping("/account")
    public String GoToUserAccount(@SessionAttribute("currentUser") UserResponseDTO user, Model model) {
        model.addAttribute("user", user);

        //TODO entweder entfernen oder echten Fallback einbauen, falls die URL manuell eingegeben wird
        if (user == null) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Kein User eingeloggt."
            );
        }

        return "user/account";
    }

    @PostMapping("/logout")
    public String logout(SessionStatus status, HttpSession session) {
        status.setComplete();   // löscht nur die @SessionAttributes
        session.invalidate();   // killt den Rest der Session
        return "redirect:/";
    }
}
