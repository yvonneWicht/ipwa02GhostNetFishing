package com.example.ghostnetfishing.service;

import com.example.ghostnetfishing.dto.UserLoginDTO;
import com.example.ghostnetfishing.dto.UserRegisterDTO;
import com.example.ghostnetfishing.entities.GhostNet;
import com.example.ghostnetfishing.entities.User;
import com.example.ghostnetfishing.repositories.GhostNetRepository;
import com.example.ghostnetfishing.repositories.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;
import java.util.UUID;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final GhostNetRepository ghostNetRepository;

    public UserService(UserRepository userRepository, GhostNetRepository ghostNetRepository) {
        this.userRepository = userRepository;
        this.ghostNetRepository = ghostNetRepository;
    }

    @Transactional
    public User createNewUser(UserRegisterDTO dto) {
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "E-Mail-Adresse bereits vorhanden.");
        } else if (dto.getFirstName().isEmpty() || dto.getLastName().isEmpty() || dto.getEmail().isEmpty() || dto.getPhoneNumber().isEmpty() || dto.getPassword().isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Bitte fülle alle Formularfelder aus.");
        } else if (!dto.getPassword().equals(dto.getPasswordRepeat())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Passwörter stimmen nicht überein.");
        }
        User newUser = new User(
                dto.getFirstName(),
                dto.getLastName(),
                dto.getEmail(),
                dto.getPhoneNumber(),
                dto.getPassword()
        );

        return userRepository.save(newUser); // ID wird automatisch generiert
    }

    @Transactional
    public User loginUser(UserLoginDTO dto) {
        System.out.println("Login versucht mit E-Mail: >" + dto.getEmail() + "<");
        User user = userRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "E-Mail-Adresse nicht bekannt."
                ));

        //TODO Passwort verschlüsseln?
        if (!user.getPassword().equals(dto.getPassword())) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED, "Falsches Passwort."
            );
        }

        return user;
    }

//    public Iterable<GhostNet> findRecoveredGhostNets(UUID id) {
//        //TODO: Liste aller zur Bergung geplanten Geisternetze des Users erstellen
//
//        return this.ghostNetRepository.findByRecoveringUser(id);
//    }
}
