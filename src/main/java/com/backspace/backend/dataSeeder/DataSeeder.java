package com.backspace.backend.dataSeeder;

import com.backspace.backend.model.Customer;
import com.backspace.backend.model.Role;
import com.backspace.backend.repository.CustomerRepository;
import com.backspace.backend.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final CustomerRepository customerRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public DataSeeder(RoleRepository roleRepository, CustomerRepository customerRepository) {
        this.roleRepository = roleRepository;
        this.customerRepository = customerRepository;
    }

    @Override
    public void run(String... args) {
        Role adminRole = roleRepository.findByName("ADMIN")
                .orElseGet(() -> roleRepository.save(new Role("ADMIN")));

        Role customerRole = roleRepository.findByName("CUSTOMER")
                .orElseGet(() -> roleRepository.save(new Role("CUSTOMER")));

        if (customerRepository.findByEmail("admin@backspace.com").isEmpty()) {
            Customer admin = new Customer();
            admin.setName("Admin");
            admin.setSurname("Admin");
            admin.setEmail("admin@backspace.com");
            admin.setPassword(passwordEncoder.encode("password123"));
            admin.setPhoneNr("0000000000");
            admin.setRole(adminRole);
            customerRepository.save(admin);
        }
    }
}
