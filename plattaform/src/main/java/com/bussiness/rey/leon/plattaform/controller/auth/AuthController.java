package com.bussiness.rey.leon.plattaform.controller.auth;

import com.bussiness.rey.leon.plattaform.dto.auth.LoginRequest;
import com.bussiness.rey.leon.plattaform.dto.auth.LoginResponse;
import com.bussiness.rey.leon.plattaform.dto.auth.Payload;
import com.bussiness.rey.leon.plattaform.model.users.User;
import com.bussiness.rey.leon.plattaform.security.JwtUtil;
import com.bussiness.rey.leon.plattaform.service.auth.AuthService;
import com.bussiness.rey.leon.plattaform.service.users.UserService;
import com.bussiness.rey.leon.plattaform.utils.Password;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    private final UserService userService;

    private final JwtUtil jwtUtil;

    private final PasswordEncoder passwordEncoder;

    public AuthController(AuthService authService, UserService userService, JwtUtil jwtUtil, PasswordEncoder passwordEncoder) {
        this.authService = authService;
        this.userService = userService;
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> authRegister(@RequestBody LoginRequest loginRequest) {
        try {
            LoginResponse loginResponse = this.authService.login(loginRequest);
            return ResponseEntity.ok(loginResponse);
        } catch (Exception e) {
            Payload payload = new Payload(loginRequest.getUsername(), null, "Authentication Failed: "+ e.getMessage());
            return ResponseEntity.internalServerError().body(new LoginResponse("", payload));
        }
    };

    @GetMapping("/encrypt/{pass}")
    public ResponseEntity<String>encrypt(@PathVariable String pass) {
        return ResponseEntity.ok((Password.hashPassword(pass)));
    }
}