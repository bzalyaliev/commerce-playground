package com.example.commerce.payment;

public interface PaymentAudit {

    void record(String orderId, PaymentStatus status);
}
