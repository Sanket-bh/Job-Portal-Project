package com.project.jobPortal.controller;

import com.project.jobPortal.dto.auth.AuthResponse;
import com.project.jobPortal.dto.auth.LoginRequest;
import com.project.jobPortal.dto.auth.RegisterRequest;
import com.project.jobPortal.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequest request) {
        if (request.getRole() == null) {
            throw new RuntimeException("Role is required");
        }
        return ResponseEntity.ok(authService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

}
