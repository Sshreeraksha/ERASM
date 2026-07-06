
package com.erasm.erasm.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.erasm.erasm.dto.ChangePasswordRequest;
import com.erasm.erasm.dto.UserResponse;
import com.erasm.erasm.entity.User;
import com.erasm.erasm.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public User createUser(@Valid @RequestBody User user) {
        return userService.createUser(user);
    }

    @GetMapping("/profile")
    public String getProfile(Authentication authentication) {

        if (authentication == null) {
            return "Authentication is NULL";
        }

        return "Name = " + authentication.getName()
                + "\nAuthorities = " + authentication.getAuthorities()
                + "\nAuthenticated = " + authentication.isAuthenticated();
    }

    @PutMapping("/change-password")
    public String changePassword(
            Authentication authentication,
            @RequestBody ChangePasswordRequest request) {

        userService.changePassword(
                authentication.getName(),
                request);

        return "Password changed successfully";
    }
    
    
}

