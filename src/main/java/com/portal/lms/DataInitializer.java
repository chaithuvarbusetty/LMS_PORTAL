package com.portal.lms;

import com.portal.lms.Model.Role;
import com.portal.lms.Repository.RoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository rr;

    public DataInitializer(RoleRepository rr){
        this.rr = rr;
    }

    @Override
    public void run(String... args) {
        if (rr.findByName("ROLE_ADMIN").isEmpty()) {
            rr.save(new Role(null, "ROLE_ADMIN"));
        }
        if (rr.findByName("ROLE_INSTRUCTOR").isEmpty()) {
            rr.save(new Role(null, "ROLE_INSTRUCTOR"));
        }
        if (rr.findByName("ROLE_STUDENT").isEmpty()) {
            rr.save(new Role(null, "ROLE_STUDENT"));
        }
    }
}
