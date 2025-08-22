package com.bussiness.rey.leon.plattaform.dto.auth;

public class LoginResponse {

    private final Payload payload;

    private final String token;

    public LoginResponse(String token, Payload payload) {
        this.payload = payload;
        this.token = token;
    }

    public Payload getPayload() {
        return payload;
    }

    public String getToken() {
        return token;
    }
}
