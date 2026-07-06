
package com.erasm.erasm.service;

import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.erasm.erasm.dto.LoginResponse;
import com.erasm.erasm.entity.User;
import com.erasm.erasm.repository.UserRepository;

@Service
public class AuthService {

    private static final Logger logger =
            LoggerFactory.getLogger(AuthService.class);

    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final AuditLogService auditLogService;

    public AuthService(UserRepository userRepository,
                       JwtService jwtService,
                       PasswordEncoder passwordEncoder,
                       AuditLogService auditLogService) {

        this.userRepository = userRepository;
        this.jwtService = jwtService;
        this.passwordEncoder = passwordEncoder;
        this.auditLogService = auditLogService;
    }

    public LoginResponse login(String email, String password) {

        Optional<User> optionalUser = userRepository.findByEmail(email);

        if (optionalUser.isEmpty()) {

            logger.warn("Invalid login attempt for {}", email);

            return new LoginResponse(
                    "Invalid email or password",
                    null
            );
        }

        User user = optionalUser.get();

        if (!passwordEncoder.matches(password, user.getPassword())) {

            logger.warn("Invalid login attempt for {}", email);

            return new LoginResponse(
                    "Invalid email or password",
                    null
            );
        }

        String token = jwtService.generateToken(
                user.getEmail(),
                user.getRole().getRoleName()
        );

        logger.info("User Login : {}", email);

        auditLogService.saveLog(
                "LOGIN",
                email,
                "User"
        );

        return new LoginResponse(
                "Login successful",
                token
        );
    }

    public void logout() {

        logger.info("User Logout");

        auditLogService.saveLog(
                "LOGOUT",
                "SYSTEM",
                "User"
        );
    }
}

