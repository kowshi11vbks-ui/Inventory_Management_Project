package com.inventoryflow.service;

import com.inventoryflow.dto.*;
import com.inventoryflow.entity.User;
import com.inventoryflow.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

@Service
public class AuthService {

    private final UserRepository users;
    private final PasswordEncoder encoder;

    public AuthService(UserRepository users, PasswordEncoder encoder) {
        this.users = users;
        this.encoder = encoder;
    }

    public AuthResponse register(RegisterRequest request) {

        if (users.existsByEmailIgnoreCase(request.email())) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "An account with this email already exists."
            );
        }

        User user = new User();

        user.setFullName(request.fullName().trim());
        user.setEmail(request.email().trim().toLowerCase());
        user.setPhone(request.phone().trim());
        user.setPassword(encoder.encode(request.password()));

        user = users.save(user);

        return new AuthResponse(
            user.getId(),
            user.getFullName(),
            user.getEmail()
        );
    }

    public AuthResponse login(LoginRequest request) {

        User user = users.findByEmailIgnoreCase(request.email().trim())
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.UNAUTHORIZED,
                "Invalid email or password."
            ));

        if (!encoder.matches(request.password(), user.getPassword())) {
            throw new ResponseStatusException(
                HttpStatus.UNAUTHORIZED,
                "Invalid email or password."
            );
        }

        return new AuthResponse(
            user.getId(),
            user.getFullName(),
            user.getEmail()
        );
    }
}