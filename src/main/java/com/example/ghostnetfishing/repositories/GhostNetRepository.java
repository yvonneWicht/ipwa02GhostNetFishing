//Repositories entsprechen DAO, implementiert automatisch SQL Logik dank Spring Framework

package com.example.ghostnetfishing.repositories;

import com.example.ghostnetfishing.entities.GhostNet;
import com.example.ghostnetfishing.entities.GhostNetState;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

//1. Parameter ist die Entity, zweiter Parameter der Typ des ID-Felds
public interface GhostNetRepository extends CrudRepository<GhostNet, UUID> {
    List<GhostNet> findAllByOrderByReportingDateDesc();
}
