package com.example.paymentapita.service.impl;

import com.example.paymentapita.config.JwtConfig;
import com.example.paymentapita.persistence.entity.Session;
import com.example.paymentapita.persistence.entity.User;
import com.example.paymentapita.persistence.repository.SessionRepository;
import com.example.paymentapita.service.SessionService;

import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class SessionServiceImpl implements SessionService {

    private final SessionRepository sessionRepository;
    private final JwtConfig jwtConfig;

    @Override
    @Transactional
    public Session createSession(User user, String token) {
        Session session = Session.builder()
                .token(token)
                .user(user)
                .expiresAt(LocalDateTime.now().plusSeconds(jwtConfig.getExpiration() / 1000))
                .active(true)
                .build();

        return sessionRepository.save(session);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean isTokenValid(String token) {
        return sessionRepository.findByTokenAndActiveTrue(token)
                .map(session -> session.getExpiresAt().isAfter(LocalDateTime.now()))
                .orElse(false);
    }

    @Override
    @Transactional
    public void invalidateSession(String token) {
        sessionRepository.findByTokenAndActiveTrue(token)
                .ifPresent(session -> {
                    session.setActive(false);
                    sessionRepository.save(session);
                });
    }

    @Override
    @Transactional
    @Scheduled(fixedRate = 3600000)
    public void cleanupExpiredSessions() {
        sessionRepository.deleteByExpiresAtBeforeAndActiveTrue(LocalDateTime.now());
    }
}