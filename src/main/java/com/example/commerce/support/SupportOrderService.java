package com.example.commerce.support;

import com.example.commerce.order.Order;
import com.example.commerce.order.OrderRepository;
import com.example.commerce.order.OrderStatus;
import com.example.commerce.order.OrderLifecycle;
import java.time.LocalDate;

public final class SupportOrderService {

    private final OrderRepository orders;
    private final OrderLifecycle lifecycle = new OrderLifecycle();

    public SupportOrderService(OrderRepository orders) {
        this.orders = orders;
    }

    public Order cancel(String orderId, LocalDate requestedOn) {
        Order order = orders.find(orderId).orElseThrow();
        Order cancelled = lifecycle.transition(order, OrderStatus.CANCELLED, requestedOn);
        orders.save(cancelled);
        return cancelled;
    }
}
