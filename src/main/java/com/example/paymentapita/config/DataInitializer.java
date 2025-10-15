package com.example.paymentapita.config;

import com.example.paymentapita.persistence.entity.User;
import com.example.paymentapita.persistence.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;


@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        // Создание тестового пользователя, если его еще нет
        if (userRepository.findByUsername("testuser").isEmpty()) {
            User testUser = User.builder()
                    .username("testuser")
                    .password(passwordEncoder.encode("password"))
                    .balance(new BigDecimal("8.00"))
                    .failedAttempts(0)
                    .build();

            userRepository.save(testUser);
            log.info("Test user created: username='testuser', password='password', balance=8.00");
        } else {
            log.info("Test user already exists");
        }
    }
}