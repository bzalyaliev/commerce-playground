package com.example.commerce.payment;

public interface PaymentGateway {

    PaymentResult charge(String orderId, long amountCents);
}
