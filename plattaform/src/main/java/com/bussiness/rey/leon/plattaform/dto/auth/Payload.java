package com.bussiness.rey.leon.plattaform.dto.auth;

import com.bussiness.rey.leon.plattaform.model.users.enums.Role;

public class Payload {

    private String username;

    private Role role;

    private String message;

    public Payload (String username, Role role, String message) {
        this.username = username;
        this.role = role;
        this.message = message;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
