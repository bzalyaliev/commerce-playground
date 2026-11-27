package com.example.commerce.payment;

import java.time.Instant;

public record PaymentAttempt(String orderId, int number, PaymentStatus status, Instant occurredAt) {

    public PaymentAttempt {
        if (number <= 0) {
            throw new IllegalArgumentException("Attempt number must be positive");
        }
    }
}
