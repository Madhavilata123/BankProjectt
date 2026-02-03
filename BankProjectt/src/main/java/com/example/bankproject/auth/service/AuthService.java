package com.example.bankproject.auth.service;

import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.bankproject.auth.dto.CreateAdminDTO;
import com.example.bankproject.auth.dto.LoginRequestDTO;
import com.example.bankproject.auth.dto.LoginResponseDTO;
import com.example.bankproject.auth.dto.RefreshTokenRequestDTO;
import com.example.bankproject.entity.User;
import com.example.bankproject.entity.enums.Role;
import com.example.bankproject.entity.enums.UserStatus;
import com.example.bankproject.repository.UserRepository;
import com.example.bankproject.security.JwtUtil;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder,
                       JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }
    public String createAdmin(CreateAdminDTO dto) {

        if (userRepository.findByEmail(dto.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        User admin = new User();
        admin.setName(dto.getName());
        admin.setEmail(dto.getEmail());
        admin.setPhone(dto.getPhone());
        admin.setPassword(passwordEncoder.encode(dto.getPassword()));
        admin.setRole(Role.ADMIN);
        admin.setStatus(UserStatus.ACTIVE);

        userRepository.save(admin);

        return "Admin user created successfully!";
    }

    // LOGIN
    public LoginResponseDTO login(LoginRequestDTO dto) {
        Optional<User> optionalUser = userRepository.findByEmail(dto.getEmail());

        if (optionalUser.isEmpty()) {
            throw new RuntimeException("Invalid email or password");
        }

        User user = optionalUser.get();

        if (user.getStatus() != UserStatus.ACTIVE) {
            throw new RuntimeException("User account is not active");
        }

        if (!passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid email or password");
        }

        String accessToken = jwtUtil.generateAccessToken(user);
        String refreshToken = jwtUtil.generateRefreshToken(user);

        return new LoginResponseDTO(accessToken, refreshToken);
    }

    // REFRESH TOKEN
    public LoginResponseDTO refreshToken(RefreshTokenRequestDTO dto) {
        String email = jwtUtil.extractEmail(dto.getRefreshToken());

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        String newAccessToken = jwtUtil.generateAccessToken(user);

        return new LoginResponseDTO(newAccessToken, dto.getRefreshToken());
    }
}
