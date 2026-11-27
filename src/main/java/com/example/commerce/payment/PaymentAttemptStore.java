package com.example.commerce.payment;

import java.util.List;

public interface PaymentAttemptStore {

    void append(PaymentAttempt attempt);

    List<PaymentAttempt> findByOrder(String orderId);
}
