package com.example.commerce.payment;

import com.example.commerce.order.Order;
import com.example.commerce.order.OrderStatus;
import com.example.commerce.pricing.CheckoutPricing;

public final class PaymentService {

    private final PaymentGateway gateway;
    private final CheckoutPricing pricing;

    public PaymentService(PaymentGateway gateway, CheckoutPricing pricing) {
        this.gateway = gateway;
        this.pricing = pricing;
    }

    public PaymentResult pay(Order order) {
        if (order.status() != OrderStatus.CREATED) {
            throw new IllegalStateException("Only created orders can be paid");
        }
        return gateway.charge(order.id(), pricing.quote(order).totalCents());
    }
}
