package com.example.ghostnetfishing.entities;


import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "app_user")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String firstName;
    private String lastName;

    //verhindert, dass zweimal die gleiche MailAdresse in der DB vorhanden ist, allerdings werden Datensätze
    // einfach überschreiben wenn man einen Post-Aufruf mit einer bereits vorhandenen Mail-Adresse ausführt
    //Datensatz ohne Mail-Adresse löst 500er Fehler aus
    @Column(unique = true, nullable = false)
    private String email;
    private String phoneNumber;
    private String password;

    public User() {}

    public User(String firstName, String lastName, String email, String phoneNumber, String password) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.password = password;
    }

    public UUID getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
