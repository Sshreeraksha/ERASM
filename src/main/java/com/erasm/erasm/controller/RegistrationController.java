package com.erasm.erasm.controller;


import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.erasm.erasm.dto.RegistrationResponse;
import com.erasm.erasm.entity.Registration;
import com.erasm.erasm.service.RegistrationService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.security.core.Authentication;
import jakarta.validation.Valid;



@RestController
@RequestMapping("/registrations")
public class RegistrationController {


    private final RegistrationService registrationService;



    public RegistrationController(RegistrationService registrationService) {

        this.registrationService = registrationService;

    }


    @PostMapping
    public Registration registerUser(@Valid @RequestBody Registration registration) {

        return registrationService.registerUser(registration);

    }



    @GetMapping
    public List<RegistrationResponse> getAllRegistrations() {

        return registrationService.getAllRegistrations();

    }
    
    @DeleteMapping("/{id}")
    public String deleteRegistration(@PathVariable Long id) {

        registrationService.deleteRegistration(id);

        return "Registration deleted successfully";

    }
    
    @GetMapping("/my")
    public List<RegistrationResponse> getMyRegistrations(
            Authentication authentication) {

        String email = authentication.getName();

        return registrationService.getMyRegistrations(email);

    }
    
    


}