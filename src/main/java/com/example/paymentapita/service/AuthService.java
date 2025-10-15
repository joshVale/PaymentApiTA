package com.example.paymentapita.service;

import com.example.paymentapita.dto.LoginRequest;
import com.example.paymentapita.dto.LoginResponse;

public interface AuthService {
    LoginResponse login(LoginRequest request);
    void logout(String token);
}
