package com.example.paymentservice.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalTime;
import java.util.Random;

@RestController
public class PaymentController {

    private static final Logger log = LoggerFactory.getLogger(PaymentController.class);
    private final Random random = new Random();

    @GetMapping("/pay")
    public String makePayment() {

        log.info("➡️ Payment service invoked at {}", LocalTime.now());

        int chance = random.nextInt(100);

        if (chance < 50) {
            log.error("❌ Payment FAILED (chance={})", chance);
            throw new RuntimeException("Payment service failed!");
        }

        log.info("✅ Payment SUCCESS (chance={})", chance);
        return "Payment successful!";
    }
}
