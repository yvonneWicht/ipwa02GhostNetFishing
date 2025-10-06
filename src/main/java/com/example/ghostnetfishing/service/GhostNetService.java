package com.example.ghostnetfishing.service;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.example.ghostnetfishing.dto.GhostNetsFullDTO;
import com.example.ghostnetfishing.dto.GhostNetReportDTO;
import com.example.ghostnetfishing.dto.GhostNetsMinimumDTO;
import com.example.ghostnetfishing.entities.GhostNet;
import com.example.ghostnetfishing.entities.GhostNetState;
import com.example.ghostnetfishing.entities.User;
import com.example.ghostnetfishing.repositories.GhostNetRepository;
import com.example.ghostnetfishing.repositories.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.server.ResponseStatusException;

import static com.example.ghostnetfishing.entities.GhostNetState.*;

@Service
public class GhostNetService {
    private final GhostNetRepository ghostNetRepository;
    private final UserRepository userRepository;

    public GhostNetService(final GhostNetRepository ghostNetRepository, final UserRepository userRepository) {
        this.ghostNetRepository = ghostNetRepository;
        this.userRepository = userRepository;
    }

    // sorgt dafür, dass die gesamte Methode ausgeführt wird, oder nichts, schlägt also ein Teil fehl, 
    // wird ein Rollback der bisher ausgeführten DB-Operationen gemacht
    // nur für Create, Update, Delete Methoden
    @Transactional
    public GhostNet createNewGhostNet(GhostNetReportDTO dto) {
        Date currentDate = new Date();

        GhostNet newGhostNet = new GhostNet(
                dto.getLatitude(),
                dto.getLongitude(),
                dto.getSizeInQm(),
                dto.getReporterFirstName(),
                dto.getReporterLastName(),
                currentDate,
                REPORTED
        );
        return ghostNetRepository.save(newGhostNet);
    }

    public List<GhostNetsFullDTO> getFullGhostNets() {
        return ghostNetRepository.findAllByOrderByReportingDateDesc()
                .stream()
                .map(ghostNet -> new GhostNetsFullDTO(
                        ghostNet.getId(),
                        ghostNet.getLatitude(),
                        ghostNet.getLongitude(),
                        ghostNet.getSizeInQm(),
                        ghostNet.getReportingDate(),
                        ghostNet.getState(),
                        ghostNet.getReporterFirstName(),
                        ghostNet.getReporterLastName(),
                        ghostNet.getRecoveringUser(),
                        ghostNet.getLastChangesUser(),
                        ghostNet.getLastChangesDate()
                ))
                .toList();
    }

    public List<GhostNetsMinimumDTO> getMinimumGhostNets() {
        return ghostNetRepository.findAllByOrderByReportingDateDesc()
                .stream()
                .map(ghostNet -> new GhostNetsMinimumDTO(
                        ghostNet.getId(),
                        ghostNet.getLatitude(),
                        ghostNet.getLongitude(),
                        ghostNet.getSizeInQm(),
                        ghostNet.getReportingDate(),
                        ghostNet.getState()
                ))
                .toList();
    }

    //TODO: nochmal vollständig die Methode durchdenken
    @Transactional
    public GhostNet updateState(UUID id, GhostNetState newState, UUID currentUserId) {
        Optional<GhostNet> existingGhostNet = ghostNetRepository.findById(id);

        Optional<User> existingCurrentUser = userRepository.findById(currentUserId);
        User currentUser = new User();
        Date currentDate = new Date();

        if (existingCurrentUser.isPresent()) {
            currentUser = existingCurrentUser.get();
        }

        if (existingGhostNet.isPresent()) {
            GhostNet ghostNetToUpdate = existingGhostNet.get();
            ghostNetToUpdate.setState(newState);

            if (newState.equals(RECOVERY_PENDING)) {
                ghostNetToUpdate.setRecoveringUser(currentUser);
            } else if (newState.equals(REPORTED) || newState.equals(MISSING)) {
                ghostNetToUpdate.setRecoveringUser(null);
            }

            ghostNetToUpdate.setLastChangesDate(currentDate);
            ghostNetToUpdate.setLastChangesUser(currentUser);
            return ghostNetRepository.save(ghostNetToUpdate);
        }
        return new GhostNet();
    }
}