package com.example.paymentapita.persistence.repository;

import com.example.paymentapita.persistence.entity.Session;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface SessionRepository extends JpaRepository<Session, Long> {

    Optional<Session> findByTokenAndActiveTrue(String token);

    void deleteByExpiresAtBeforeAndActiveTrue(LocalDateTime dateTime);
}
