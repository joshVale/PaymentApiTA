package com.example.paymentapita.service.impl;

import com.example.paymentapita.dto.PaymentResponse;
import com.example.paymentapita.persistence.entity.Payment;
import com.example.paymentapita.persistence.entity.User;
import com.example.paymentapita.persistence.repository.PaymentRepository;
import com.example.paymentapita.persistence.repository.UserRepository;
import com.example.paymentapita.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private static final BigDecimal PAYMENT_AMOUNT = new BigDecimal("1.10");

    private final UserRepository userRepository;
    private final PaymentRepository paymentRepository;

    @Override
    @Transactional(isolation = Isolation.SERIALIZABLE)
    public PaymentResponse processPayment(String username) {
        User user = userRepository.findByUsername(username)
                .flatMap(u -> userRepository.findByIdWithLock(u.getId()))
                .orElseThrow(() -> new RuntimeException("User not found"));

        BigDecimal currentBalance = user.getBalance();

        if (currentBalance.compareTo(PAYMENT_AMOUNT) < 0) {
            throw new RuntimeException("Insufficient funds");
        }

        BigDecimal newBalance = currentBalance.subtract(PAYMENT_AMOUNT);

        Payment payment = Payment.builder()
                .user(user)
                .amount(PAYMENT_AMOUNT)
                .balanceBefore(currentBalance)
                .balanceAfter(newBalance)
                .build();

        user.setBalance(newBalance);

        paymentRepository.save(payment);
        userRepository.save(user);

        return PaymentResponse.builder()
                .paymentId(payment.getId())
                .amount(PAYMENT_AMOUNT.toString())
                .balanceBefore(currentBalance.toString())
                .balanceAfter(newBalance.toString())
                .timestamp(payment.getCreatedAt().toString())
                .build();
    }
}
