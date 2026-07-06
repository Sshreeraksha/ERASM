
package com.erasm.erasm.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.erasm.erasm.dto.ChangePasswordRequest;
import com.erasm.erasm.dto.UserResponse;
import com.erasm.erasm.entity.Role;
import com.erasm.erasm.entity.User;
import com.erasm.erasm.repository.RoleRepository;
import com.erasm.erasm.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuditLogService auditLogService;

    public UserService(UserRepository userRepository,
                       RoleRepository roleRepository,
                       PasswordEncoder passwordEncoder,
                       AuditLogService auditLogService) {

        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.auditLogService = auditLogService;
    }

    // Register User
    public User saveUser(User user) {

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        User savedUser = userRepository.save(user);

        auditLogService.saveLog(
                "CREATE",
                "SYSTEM",
                "User"
        );

        return savedUser;
    }

    // Create Employee User
    public User createUser(User user) {

        Role employeeRole = roleRepository.findByRoleName("EMPLOYEE");

        user.setRole(employeeRole);

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        User savedUser = userRepository.save(user);

        auditLogService.saveLog(
                "CREATE",
                "SYSTEM",
                "User"
        );

        return savedUser;
    }

    // User Profile
    public UserResponse getProfile(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getRole().getRoleName()
        );
    }

    // Change Password
    public void changePassword(String email,
                               ChangePasswordRequest request) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(
                request.getCurrentPassword(),
                user.getPassword())) {

            throw new RuntimeException("Current password is incorrect");
        }

        user.setPassword(
                passwordEncoder.encode(request.getNewPassword()));

        userRepository.save(user);

        auditLogService.saveLog(
                "CHANGE_PASSWORD",
                email,
                "User"
        );
    }
}
