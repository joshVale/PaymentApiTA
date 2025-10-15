package com.example.paymentapita.controller;

import com.example.paymentapita.dto.PaymentRequest;
import com.example.paymentapita.dto.PaymentResponse;
import com.example.paymentapita.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/payment")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping
    public ResponseEntity<PaymentResponse> processPayment(
            Authentication authentication,
            @RequestBody(required = false) PaymentRequest request) {

        String username = authentication.getName();
        PaymentResponse response = paymentService.processPayment(username);
        return ResponseEntity.ok(response);
    }
}