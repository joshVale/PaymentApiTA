package com.example.paymentapita.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "jwt")
@Setter
@Getter
public class JwtConfig {
    private String secret = "your-secret-key-change-in-production-minimum-256-bits-long";
    private long expiration = 86400000; // 24 hours
}