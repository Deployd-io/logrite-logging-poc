package com.logrite.poc.controller;

import com.logrite.poc.model.User;
import com.logrite.poc.service.AuthService;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/auth")
public class AuthController {
private static final Logger log = LoggerFactory.getLogger(AuthController.class);

    private final AuthService authService;

    public AuthController(
            AuthService authService) {

        this.authService = authService;
    }

    @PostMapping("/login")
    public User login(
            @RequestParam String username,
            @RequestParam String password) {

		log.warn("login(username,password)={},<redacted>: SOC2-AUDIT [CC6.1]: Password reset operation performed for user {}", username, username);
		log.warn("login(username,password)={},<redacted>: SOC2-AUDIT [CC7.3]: Security incident detected", username);
        return authService.login(
                username,
                password
        );
    }
}