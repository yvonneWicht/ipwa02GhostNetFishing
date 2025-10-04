package com.example.ghostnetfishing.repositories;

import com.example.ghostnetfishing.entities.User;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;
import java.util.Optional;

//1. Parameter ist die Entity, zweiter Parameter der Typ des ID-Felds
@Repository
public interface UserRepository extends CrudRepository<User, UUID> {
    boolean existsByEmail(String email);

    Optional<User> findByEmail(String email);
    Optional<User> findByEmailAndPassword(String email, String password);
}
