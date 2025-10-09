//Repositories entsprechen DAO, implementiert automatisch SQL Logik dank Spring Framework

package com.ghostnetfishing.repositories;

import com.ghostnetfishing.model.entities.GhostNet;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.UUID;

//1. Parameter ist die Entity, zweiter Parameter der Typ des ID-Felds
public interface GhostNetRepository extends CrudRepository<GhostNet, UUID> {
    List<GhostNet> findAllByOrderByReportingDateDesc();
}
