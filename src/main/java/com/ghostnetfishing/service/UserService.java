package com.ghostnetfishing.service;

import com.ghostnetfishing.model.dto.UserLoginDTO;
import com.ghostnetfishing.model.dto.UserRegisterDTO;
import com.ghostnetfishing.model.entities.User;
import com.ghostnetfishing.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UserService {
    private final UserRepository userRepository;
    //Kmbination aus Bean und Autowired sorgt dafür, dass nur ein Objekt erzeugt wird, welches überall genutzt wird
    @Autowired
    private PasswordEncoder passwordEncoder;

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

        String hashedPassword = passwordEncoder.encode(dto.getPassword());
        User newUser = new User(
                dto.getFirstName(),
                dto.getLastName(),
                dto.getEmail(),
                dto.getPhoneNumber(),
                hashedPassword
        );

        return userRepository.save(newUser); // ID wird automatisch generiert
    }

    @Transactional
    public User loginUser(UserLoginDTO dto) {
        User user = userRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "E-Mail-Adresse nicht bekannt."
                ));

        if (!passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED, "Falsches Passwort."
            );
        }

        return user;
    }
}
