package com.example.commerce.order;

import java.time.LocalDate;
import java.util.Set;

public final class OrderLifecycle {

    public Order transition(Order order, OrderStatus next, LocalDate date) {
        Set<OrderStatus> allowed = switch (order.status()) {
            case CREATED -> Set.of(OrderStatus.PAID, OrderStatus.CANCELLED);
            case PAID -> Set.of(OrderStatus.SHIPPED, OrderStatus.CANCELLED);
            case SHIPPED -> Set.of(OrderStatus.DELIVERED);
            case DELIVERED, CANCELLED -> Set.of();
        };
        if (!allowed.contains(next)) {
            throw new IllegalStateException("Invalid transition: " + order.status() + " -> " + next);
        }
        return order.withStatus(next, next == OrderStatus.DELIVERED ? date : null);
    }
}
