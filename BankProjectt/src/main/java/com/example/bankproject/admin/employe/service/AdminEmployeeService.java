package com.example.bankproject.admin.employe.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.bankproject.admin.employe.dto.CreateEmployeeDTO;
import com.example.bankproject.admin.employe.dto.UpdateEmployeeDTO;
import com.example.bankproject.admin.employe.dto.UpdateEmployeeStatusDTO;
import com.example.bankproject.entity.User;
import com.example.bankproject.entity.enums.Role;
import com.example.bankproject.entity.enums.UserStatus;
import com.example.bankproject.repository.UserRepository;

@Service
public class AdminEmployeeService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminEmployeeService(UserRepository userRepository,
                                PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // CREATE EMPLOYEE
    public User createEmployee(CreateEmployeeDTO dto) {

        if (userRepository.findByEmail(dto.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPhone(dto.getPhone());
        user.setRole(Role.EMPLOYEE);
        user.setStatus(UserStatus.ACTIVE);
        user.setPassword(passwordEncoder.encode(dto.getPassword()));

        return userRepository.save(user);
    }

    // UPDATE EMPLOYEE
    public User updateEmployee(Long id, UpdateEmployeeDTO dto) {
        User employee = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());

        return userRepository.save(employee);
    }

    // UPDATE EMPLOYEE STATUS
    public User updateEmployeeStatus(Long id, UpdateEmployeeStatusDTO dto) {
        User employee = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        employee.setStatus(dto.getStatus());

        return userRepository.save(employee);
    }
}
