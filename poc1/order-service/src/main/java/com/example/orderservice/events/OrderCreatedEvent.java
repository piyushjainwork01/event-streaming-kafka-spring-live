package com.example.orderservice.events;

public record OrderCreatedEvent(Long orderId, Double amount) {
}
