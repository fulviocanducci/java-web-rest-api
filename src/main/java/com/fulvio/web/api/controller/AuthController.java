package com.fulvio.web.api.controller;

import com.fulvio.web.api.config.ApiRoutes;
import com.fulvio.web.api.dto.auth.LoginRequest;
import com.fulvio.web.api.dto.auth.LoginResponse;
import com.fulvio.web.api.entity.User;
import com.fulvio.web.api.services.JwtService;
import com.fulvio.web.api.services.UserService;

import jakarta.validation.Valid;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(ApiRoutes.AUTH)
public class AuthController {

    private final JwtService jwtService;
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    public AuthController(JwtService jwtService, UserService userService, PasswordEncoder passwordEncoder) {
        this.jwtService = jwtService;
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {

        User user = userService.findByEmail(request.getUsername());
        if (user == null) {
            throw new RuntimeException("Invalid credentials");
        }
        if (passwordEncoder.matches(request.getPassword(), user.getPassword()) == false) {
            throw new RuntimeException("Invalid credentials");
        }
        String token = jwtService.generateToken(user.getEmail());
        return new LoginResponse(token);
    }
}