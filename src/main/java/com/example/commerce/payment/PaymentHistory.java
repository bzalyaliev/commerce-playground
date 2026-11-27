package com.example.commerce.payment;

import java.util.List;
import java.util.Optional;

public final class PaymentHistory {

    private final PaymentAttemptStore store;

    public PaymentHistory(PaymentAttemptStore store) {
        this.store = store;
    }

    public List<PaymentAttempt> attempts(String orderId) {
        return store.findByOrder(orderId);
    }

    public Optional<PaymentStatus> latestStatus(String orderId) {
        List<PaymentAttempt> history = attempts(orderId);
        return history.isEmpty() ? Optional.empty() : Optional.of(history.getLast().status());
    }
}
