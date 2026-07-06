package com.erasm.erasm.config;


import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.erasm.erasm.entity.Role;
import com.erasm.erasm.repository.RoleRepository;



@Component
public class DataInitializer implements CommandLineRunner {


    private final RoleRepository roleRepository;


    public DataInitializer(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }



    @Override
    public void run(String... args) throws Exception {


        if(roleRepository.count() == 0) {


            Role admin = new Role();
            admin.setRoleName("ADMIN");


            Role deliveryManager = new Role();
            deliveryManager.setRoleName("DELIVERY_MANAGER");


            Role resourceManager = new Role();
            resourceManager.setRoleName("RESOURCE_MANAGER");


            Role employee = new Role();
            employee.setRoleName("EMPLOYEE");


            Role auditor = new Role();
            auditor.setRoleName("AUDITOR");


            roleRepository.save(admin);
            roleRepository.save(deliveryManager);
            roleRepository.save(resourceManager);
            roleRepository.save(employee);
            roleRepository.save(auditor);

        }

    }

}