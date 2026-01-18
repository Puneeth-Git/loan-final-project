package com.fintech.loan.los.controller;

import com.fintech.loan.los.dto.LoginRequestDto;
import com.fintech.loan.los.dto.UserRegistrationRequestDto;
import com.fintech.loan.los.dto.AuthResponseDto;
import com.fintech.loan.los.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDto> login(
            @Valid @RequestBody LoginRequestDto request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@Valid @RequestBody UserRegistrationRequestDto request) {
        authService.registerUser(request);
        return ResponseEntity.ok("User registered successfully");
    }
}
