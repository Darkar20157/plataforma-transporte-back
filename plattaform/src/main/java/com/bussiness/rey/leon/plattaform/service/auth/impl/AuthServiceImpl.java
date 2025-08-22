package com.bussiness.rey.leon.plattaform.service.auth.impl;

import com.bussiness.rey.leon.plattaform.dto.auth.LoginRequest;
import com.bussiness.rey.leon.plattaform.dto.auth.LoginResponse;
import com.bussiness.rey.leon.plattaform.dto.auth.Payload;
import com.bussiness.rey.leon.plattaform.model.users.User;
import com.bussiness.rey.leon.plattaform.security.JwtUtil;
import com.bussiness.rey.leon.plattaform.service.auth.AuthService;
import com.bussiness.rey.leon.plattaform.service.users.UserService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserService usersService;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtService;

    public AuthServiceImpl(UserService usersService, PasswordEncoder passwordEncoder, JwtUtil jwtService) {
        this.usersService = usersService;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }


    @Override
    public LoginResponse login(LoginRequest loginRequest) {
        try {
            User user = this.usersService.getFindByUsername(loginRequest.getUsername());
            if(user == null) {
                throw new UsernameNotFoundException("User not found");
            }
            if(!passwordEncoder.matches(loginRequest.getPasswordHash(), user.getPasswordHash())) {
                throw new RuntimeException("Invalid credentials");
            }
            String token = this.jwtService.generateToken(user);
            Payload payload = new Payload(user.getUsername(), user.getRole(), "Successful Authentication");
            return new LoginResponse(token, payload);
        }catch (Exception ex) {
            throw new RuntimeException(ex.getMessage());
        }
    }
}