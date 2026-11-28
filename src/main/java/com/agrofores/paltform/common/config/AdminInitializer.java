package com.agrofores.paltform.common.config;

import com.agrofores.paltform.user.model.data.UserRole;
import com.agrofores.paltform.user.model.entity.User;
import com.agrofores.paltform.user.repository.UserRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class AdminInitializer implements ApplicationRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    public AdminInitializer(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(ApplicationArguments args) {
        Scanner scanner = new Scanner(System.in);

        if (userRepository.findAllByUserRole(UserRole.ADMIN).isEmpty()) {

            User adminUser = new User();
            adminUser.setEmail("admin@agroforestry.dz");
            adminUser.setPassword(passwordEncoder.encode("123456"));
            adminUser.setFullName("mohamed zine eddine");
            adminUser.setEnabled(true);
            adminUser.setUserRole(UserRole.ADMIN);
            adminUser.setHasPermission(true);
            userRepository.save(adminUser);
            System.out.println("Admin user created with email: " + "admin@agroforestry.dz");
        } else {
            System.out.println("Admin user already exists.");
        }
    }
}