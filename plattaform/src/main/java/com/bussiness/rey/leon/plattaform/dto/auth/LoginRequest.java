package com.bussiness.rey.leon.plattaform.dto.auth;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

public class LoginRequest {

    @Valid
    @NotBlank(message = "El usuario es necesario para la authentication")
    private String username;

    @Valid
    @NotBlank(message = "La contraseña es obligatoria")
    private String passwordHash;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }
}
