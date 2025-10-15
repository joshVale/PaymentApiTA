package com.example.paymentapita.service.impl;

import com.example.paymentapita.dto.LoginRequest;
import com.example.paymentapita.dto.LoginResponse;
import com.example.paymentapita.persistence.entity.User;
import com.example.paymentapita.persistence.repository.UserRepository;
import com.example.paymentapita.security.JwtService;
import com.example.paymentapita.service.AuthService;

import com.example.paymentapita.service.SessionService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private static final int MAX_FAILED_ATTEMPTS = 5;
    private static final int LOCK_DURATION_MINUTES = 15;

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final SessionService sessionService;

    @Override
    @Transactional
    public LoginResponse login(LoginRequest request) {
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("Invalid username or password"));

        if (user.getLockedUntil() != null && user.getLockedUntil().isAfter(LocalDateTime.now())) {
            throw new RuntimeException("Account is locked. Try again later.");
        }

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            handleFailedLogin(user);
            throw new RuntimeException("Invalid username or password");
        }

        resetFailedAttempts(user);

        String token = jwtService.generateToken(user.getUsername(), user.getId());

        sessionService.createSession(user, token);

        return LoginResponse.builder()
                .token(token)
                .username(user.getUsername())
                .balance(user.getBalance().toString())
                .build();
    }

    @Override
    @Transactional
    public void logout(String token) {
        sessionService.invalidateSession(token);
    }

    private void handleFailedLogin(User user) {
        int attempts = user.getFailedAttempts() + 1;
        user.setFailedAttempts(attempts);

        if (attempts >= MAX_FAILED_ATTEMPTS) {
            user.setLockedUntil(LocalDateTime.now().plusMinutes(LOCK_DURATION_MINUTES));
            user.setFailedAttempts(0);
        }

        userRepository.save(user);
    }

    private void resetFailedAttempts(User user) {
        user.setFailedAttempts(0);
        user.setLockedUntil(null);
        userRepository.save(user);
    }
}