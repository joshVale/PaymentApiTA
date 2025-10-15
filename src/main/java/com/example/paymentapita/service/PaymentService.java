package com.example.paymentapita.service;

import com.example.paymentapita.dto.PaymentResponse;

public interface PaymentService {
    PaymentResponse processPayment(String username);
}
