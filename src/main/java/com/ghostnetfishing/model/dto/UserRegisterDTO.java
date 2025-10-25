package com.ghostnetfishing.model.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class UserRegisterDTO {
    @NotBlank(message = "Vorname darf nicht leer sein.")
    private String firstName;
    @NotBlank(message = "Nachname darf nicht leer sein.")
    private String lastName;
    @NotBlank(message = "E-Mail darf nicht leer sein.")
    @Email(message = "Bitte gib eine gültige E-Mail-Adresse ein.")
    private String email;
    @NotBlank(message = "Telefon-Nummer darf nicht leer sein.")
    private String phoneNumber;
    @NotBlank(message = "Passwort darf nicht leer sein.")
    private String password;
    @NotBlank(message = "Passwort-Wiederholung darf nicht leer sein.")
    private String passwordRepeat;

    public UserRegisterDTO() {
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

    public String getPasswordRepeat() {
        return passwordRepeat;
    }

    public void setPasswordRepeat(String passwordRepeat) {
        this.passwordRepeat = passwordRepeat;
    }
}
