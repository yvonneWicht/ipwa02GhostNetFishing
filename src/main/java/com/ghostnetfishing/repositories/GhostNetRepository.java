package com.ghostnetfishing.repositories;

import com.ghostnetfishing.model.entities.GhostNet;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

@Repository
public interface GhostNetRepository extends CrudRepository<GhostNet, UUID> {
    List<GhostNet> findAllByOrderByReportingDateDesc();
}
