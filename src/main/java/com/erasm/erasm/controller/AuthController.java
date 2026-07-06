
package com.erasm.erasm.controller;

import org.springframework.web.bind.annotation.*;

import com.erasm.erasm.dto.LoginRequest;
import com.erasm.erasm.dto.LoginResponse;
import com.erasm.erasm.service.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {

        return authService.login(
                request.getEmail(),
                request.getPassword()
        );
    }

    @PostMapping("/logout")
    public String logout() {

        authService.logout();

        return "Logout successful";
    }
}

