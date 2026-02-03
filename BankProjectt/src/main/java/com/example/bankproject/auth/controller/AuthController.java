package com.example.bankproject.auth.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.bankproject.auth.dto.CreateAdminDTO;
import com.example.bankproject.auth.dto.LoginRequestDTO;
import com.example.bankproject.auth.dto.LoginResponseDTO;
import com.example.bankproject.auth.dto.RefreshTokenRequestDTO;
import com.example.bankproject.auth.service.AuthService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/admin")
    public String createAdmin(@RequestBody CreateAdminDTO dto) {
        return authService.createAdmin(dto);
    }

    @PostMapping("/login")
    public LoginResponseDTO login(@RequestBody LoginRequestDTO dto) {
        return authService.login(dto);
    }

    @PostMapping("/refresh-token")
    public LoginResponseDTO refresh(@RequestBody RefreshTokenRequestDTO dto) {
        return authService.refreshToken(dto);
    }

    @PostMapping("/logout")
    public String logout() {
        return "Logged out successfully";
    }
}
