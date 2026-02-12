package com.hashedin.huspark.controller;

import com.hashedin.huspark.dto.AuthDTOs.*;
import com.hashedin.huspark.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    // Admin routes
    @PostMapping("/admin/register")
    public ResponseEntity<String> registerAdmin(@Valid @RequestBody AdminRegisterRequest request) {
        authService.registerAdmin(request);
        return new ResponseEntity<>("Admin registered successfully", HttpStatus.CREATED);
    }

    @PostMapping("/admin/login")
    public ResponseEntity<TokenResponse> loginAdmin(@Valid @RequestBody AdminLoginRequest request) {
        return ResponseEntity.ok(authService.loginAdmin(request));
    }

    // Customer & Expert routes
    @PostMapping("/register")
    public ResponseEntity<String> registerPublic(@Valid @RequestBody PublicRegisterRequest request) {
        authService.registerPublic(request);
        return new ResponseEntity<>("User registered successfully", HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<TokenResponse> loginPublic(@Valid @RequestBody PublicLoginRequest request) {
        return ResponseEntity.ok(authService.loginPublic(request));
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout() {
        return ResponseEntity.noContent().build();
    }
}
