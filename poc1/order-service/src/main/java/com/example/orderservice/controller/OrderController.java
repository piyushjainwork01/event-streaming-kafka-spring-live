package com.example.orderservice.controller;

import com.example.orderservice.events.OrderCreatedEvent;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.time.LocalTime;

@RestController
public class OrderController {

    private static final Logger log = LoggerFactory.getLogger(OrderController.class);

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;

    private static final String PAYMENT_URL = "http://PAYMENT-SERVICE/pay";

    @GetMapping("/order")
    @Retry(name = "paymentService")
    @CircuitBreaker(name = "paymentService", fallbackMethod = "fallbackResponse")
    public String placeOrder() {

        log.info("🟡 placeOrder() called at {}", LocalTime.now());
        log.info("➡️ Calling payment-service...");

        String response = restTemplate.getForObject(PAYMENT_URL, String.class);

        log.info("✅ Payment response received: {}", response);

        // 🔥 STEP-1 SAGA START → publish event to Kafka
        OrderCreatedEvent event = new OrderCreatedEvent(1L, 500.0);
        kafkaTemplate.send("order-created", event);

        log.info("📤 OrderCreatedEvent published to Kafka: {}", event);

        return "Order placed. " + response;
    }

    // fallback if payment service fails
    public String fallbackResponse(Throwable ex) {

        log.warn("🚨 FALLBACK triggered at {}", LocalTime.now());
        log.warn("Reason: {}", ex.toString());

        return "Payment service is down. Please try again later.";
    }
}
