package com.example.commerce.payment;

import java.util.Objects;

public record PaymentResult(PaymentStatus status, String reference) {

    public PaymentResult {
        Objects.requireNonNull(status);
        Objects.requireNonNull(reference);
    }
}
