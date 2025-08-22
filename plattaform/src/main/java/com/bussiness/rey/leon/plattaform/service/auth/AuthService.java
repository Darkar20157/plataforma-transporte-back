package com.bussiness.rey.leon.plattaform.service.auth;

import com.bussiness.rey.leon.plattaform.dto.auth.LoginRequest;
import com.bussiness.rey.leon.plattaform.dto.auth.LoginResponse;
import com.bussiness.rey.leon.plattaform.model.users.User;

public interface AuthService {

    LoginResponse login(LoginRequest loginRequest);
}