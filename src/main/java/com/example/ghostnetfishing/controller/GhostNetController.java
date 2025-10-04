package com.example.ghostnetfishing.controller;

import com.example.ghostnetfishing.dto.GhostNetReportDTO;
import com.example.ghostnetfishing.dto.GhostNetsFullDTO;
import com.example.ghostnetfishing.dto.UserResponseDTO;
import com.example.ghostnetfishing.entities.GhostNetState;
import com.example.ghostnetfishing.repositories.GhostNetRepository;
import com.example.ghostnetfishing.service.GhostNetService;
import com.example.ghostnetfishing.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class GhostNetController {
    private final UserService UserService;
    private final GhostNetService ghostNetService;
    private final GhostNetRepository ghostNetRepository;

    public GhostNetController(UserService UserService, GhostNetService ghostNetService, GhostNetRepository ghostNetRepository) {
        this.UserService = UserService;
        this.ghostNetService = ghostNetService;
        this.ghostNetRepository = ghostNetRepository;
    }

    @GetMapping("/")
    public String home(Model model, HttpSession session) {

        //Model hat eine Gültigkeit nur für den einen Request
        model.addAttribute("pageTitle", "GhostNetFishing");
        model.addAttribute("states", GhostNetState.values());

        //So wird jedesmal wenn die Seite geladen wird ein Datenbankabruf gestartet,
        // macht aber durchaus Sinn, da ja andere Leute parallel eingeloggt sein könnten

        if (session.getAttribute("currentUser") != null) {
            model.addAttribute("ghostNets", ghostNetService.getFullGhostNets());
        } else {
            model.addAttribute("ghostNets", ghostNetService.getMinimumGhostNets());
        }

        return "index"; //das return-Statement sucht das Thymeleaf-Template mit dem entsprechenden Namen
    }

    //Da HTML nur GET und POST kann hier ein PostMapping und kein PUT-Mapping
    @PostMapping("/")
    public String changeGhostNetState(@ModelAttribute GhostNetsFullDTO ghostNet, RedirectAttributes redirectAttributes){
        ghostNetService.updateState(ghostNet);
        redirectAttributes.addFlashAttribute("successMessage", "Status erfolgreich geändert");
        return "redirect:/";
    }

    @GetMapping("/ghostNets/report")
    public String goToGhostNetReport(Model model, HttpSession session) {
        GhostNetReportDTO dto = new GhostNetReportDTO();
        UserResponseDTO user = (UserResponseDTO) session.getAttribute("currentUser");

        if(user !=null) {
            dto.setReporterFirstName(user.getFirstName());
            dto.setReporterLastName(user.getLastName());
        }

        model.addAttribute("pageTitle", "Geisternetz melden");
        model.addAttribute("ghostNetReportDTO", dto);

        return "/ghostNets/report";
    }

    @PostMapping("ghostNets/report")
    public String reportGhostNet(@ModelAttribute("ghostNetReportDTO") GhostNetReportDTO dto, RedirectAttributes redirectAttributes, Model model) {
        try {
            ghostNetService.createNewGhostNet(dto);
            redirectAttributes.addFlashAttribute("successMessage", "Geisternetz erfolgreich registriert");
            return "redirect:/ghostNets/report";
        } catch (ResponseStatusException e) {
            model.addAttribute("errorMessage", e.getReason());
            return "/ghostNets/report";
        }
    }

}
