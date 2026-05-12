package com.fulvio.web.api.controller;

import com.fulvio.web.api.config.ApiRoutes;
import com.fulvio.web.api.entity.User;
import com.fulvio.web.api.services.UserService;

import org.springframework.web.bind.annotation.*;

import org.springframework.security.core.Authentication;

@RestController
@RequestMapping(ApiRoutes.USERS)
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/me")
    public User me(Authentication authentication) {
        String email = authentication.getName();
        User user = userService.findByEmail(email);
        return user;
    }

    @PostMapping
    public User save(@RequestBody User user) {
        return userService.save(user);
    }

}
