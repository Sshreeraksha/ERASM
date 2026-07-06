package com.erasm.erasm.service;


import java.util.List;

import org.springframework.stereotype.Service;

import com.erasm.erasm.entity.Registration;
import com.erasm.erasm.repository.RegistrationRepository;
import java.util.stream.Collectors;

import com.erasm.erasm.dto.RegistrationResponse;



@Service
public class RegistrationService {


    private final RegistrationRepository registrationRepository;



    public RegistrationService(RegistrationRepository registrationRepository) {

        this.registrationRepository = registrationRepository;

    }



    public Registration registerUser(Registration registration) {

        return registrationRepository.save(registration);

    }



    public List<RegistrationResponse> getAllRegistrations() {

        return registrationRepository.findAll()
                .stream()
                .map(registration -> new RegistrationResponse(
                        registration.getId(),
                        registration.getUser().getName(),
                        registration.getUser().getEmail(),
                        registration.getEvent().getTitle(),
                        registration.getRegistrationDate()
                ))
                .collect(Collectors.toList());

    }
    
    public void deleteRegistration(Long id) {

        registrationRepository.deleteById(id);

    }

    public List<RegistrationResponse> getMyRegistrations(String email) {

        return registrationRepository.findByUserEmail(email)
                .stream()
                .map(registration -> new RegistrationResponse(
                        registration.getId(),
                        registration.getUser().getName(),
                        registration.getUser().getEmail(),
                        registration.getEvent().getTitle(),
                        registration.getRegistrationDate()
                ))
                .collect(Collectors.toList());

    }
    
    

}