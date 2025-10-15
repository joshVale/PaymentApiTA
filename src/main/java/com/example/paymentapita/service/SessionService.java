package com.example.paymentapita.service;

import com.example.paymentapita.persistence.entity.Session;
import com.example.paymentapita.persistence.entity.User;

public interface SessionService {
    Session createSession(User user, String token);
    boolean isTokenValid(String token);
    void invalidateSession(String token);
    void cleanupExpiredSessions();
}
