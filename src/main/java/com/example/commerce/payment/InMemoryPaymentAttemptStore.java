package com.example.commerce.payment;

import java.util.ArrayList;
import java.util.List;

public final class InMemoryPaymentAttemptStore implements PaymentAttemptStore {

    private final List<PaymentAttempt> attempts = new ArrayList<>();

    @Override
    public synchronized void append(PaymentAttempt attempt) {
        attempts.add(attempt);
    }

    @Override
    public synchronized List<PaymentAttempt> findByOrder(String orderId) {
        return attempts.stream().filter(attempt -> attempt.orderId().equals(orderId)).toList();
    }
}
