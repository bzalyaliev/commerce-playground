package com.example.commerce.payment;

public record RetrySettings(int maxAttempts) {

    public RetrySettings {
        if (maxAttempts < 1 || maxAttempts > 5) {
            throw new IllegalArgumentException("Attempts must be between one and five");
        }
    }
}
