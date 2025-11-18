package de.htw.wahlomat.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/**
 * JSON-Daten, die das Frontend beim Login sendet.
 */
public class LoginRequest {

    @NotBlank
    @Email
    private String email;

    @NotBlank
    private String passwort;

    public LoginRequest() {
    }

    public String getEmail() {
        return email;
    }

    public String getPasswort() {
        return passwort;
    }
}

