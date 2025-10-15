package com.example.paymentapita;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class PaymentApiTaApplication {

    public static void main(String[] args) {
        SpringApplication.run(PaymentApiTaApplication.class, args);
    }

}
