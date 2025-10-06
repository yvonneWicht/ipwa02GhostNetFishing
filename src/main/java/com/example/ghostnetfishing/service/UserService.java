package com.example.ghostnetfishing.service;

import com.example.ghostnetfishing.dto.UserLoginDTO;
import com.example.ghostnetfishing.dto.UserRegisterDTO;
import com.example.ghostnetfishing.entities.User;
import com.example.ghostnetfishing.repositories.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional
    public User createNewUser(UserRegisterDTO dto) {
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "E-Mail-Adresse bereits vorhanden.");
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
}
