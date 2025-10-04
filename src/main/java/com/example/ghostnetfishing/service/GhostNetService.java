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
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.server.ResponseStatusException;

@Service
public class GhostNetService {
    private final GhostNetRepository ghostNetRepository;
    private final UserRepository UserRepository;

    public GhostNetService(final GhostNetRepository ghostNetRepository, final UserRepository UserRepository) {
        this.ghostNetRepository = ghostNetRepository;
        this.UserRepository = UserRepository;
    }

    // sorgt dafür, dass die gesamte Methode ausgeführt wird, oder nichts, schlägt also ein Teil fehl, 
    // wird ein Rollback der bisher ausgeführten DB-Operationen gemacht
    // nur für Create, Update, Delete Methoden
    @Transactional
    public GhostNet createNewGhostNet(GhostNetReportDTO dto) {
        if (dto.getLatitude() == null ||
                dto.getLongitude() == null ||
                dto.getSizeInQm() == null ||
                dto.getReporterFirstName().isEmpty() ||
                dto.getReporterLastName().isEmpty()) {
            //TODO Exception kann zentral abgelegt werden, da aktuell Duplicated Code
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Bitte fülle alle Formularfelder aus.");
        }

        Date currentDate = new Date();

        GhostNet newGhostNet = new GhostNet(
                dto.getLatitude(),
                dto.getLongitude(),
                dto.getSizeInQm(),
                currentDate,
                GhostNetState.REPORTED
        );
        return ghostNetRepository.save(newGhostNet);
    }

    @Transactional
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
                        ghostNet.getReporterPhoneNumber(),
                        ghostNet.getRecoveringUser()
                ))
                .toList();
    }

    @Transactional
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

    @Transactional
    public GhostNet updateState(GhostNetsFullDTO ghostNet) {
        Optional<GhostNet> existingGhostNet = ghostNetRepository.findById(ghostNet.getId());

        if(existingGhostNet.isPresent()) {
            GhostNet ghostNetToUpdate = existingGhostNet.get();
            System.out.println("Status aus Formular: " + ghostNet.getState());
            //TODO: der Status wird nicht erkannt, im GhostNet wird dann <null> in der Spalte eingetragen
            ghostNetToUpdate.setState(ghostNet.getState());
            //Der null-Wert wird im GhostNet gespeichert
            return ghostNetRepository.save(ghostNetToUpdate);
        }

        //TODO: wenn state auf Bergung bevorstehend gebracht wird, UserID der bergenden Person hinzufügen
//        Ist der Ausgangsstatus Bergung bevorstehend und das wird geändert, wird die User-ID wieder entfernt

        return new GhostNet();

    }
}