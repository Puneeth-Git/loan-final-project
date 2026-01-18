package com.fintech.loan.los;

import com.fintech.loan.los.entity.User;
import com.fintech.loan.los.repository.UserRepository;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class LoanOriginationApplication {

    // Initialize Log4j2 logger
    private static final Logger logger = LogManager.getLogger(LoanOriginationApplication.class);

    public static void main(String[] args) {
        logger.info("Starting Loan Origination Application...");
        SpringApplication.run(LoanOriginationApplication.class, args);
        logger.info("Loan Origination Application started successfully!");
    }

    // Add a CommandLineRunner to create a test user with encoded password
    @Bean
    CommandLineRunner run(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            // Check if test user already exists
            if (userRepository.findByUsername("puneeth").isEmpty()) {
                User user = new User();
                user.setUsername("puneeth");
                user.setPassword(passwordEncoder.encode("puneeth123")); // Encode password
                user.setRole("USER"); // Role must be USER or ADMIN
                userRepository.save(user);
                logger.info("Test user created: username='puneeth', password='puneeth123'");
            } else {
                logger.info("Test user already exists");
            }
        };
    }
}
