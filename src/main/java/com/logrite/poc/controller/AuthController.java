package com.logrite.poc.controller;

import com.logrite.poc.model.User;
import com.logrite.poc.service.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(
            AuthService authService) {

        this.authService = authService;
    }

    @PostMapping("/login")
    public User login(
            @RequestParam String username,
            @RequestParam String password) {

        return authService.login(
                username,
                password
        );
    }
}