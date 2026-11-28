package com.example.commerce.support;

import com.example.commerce.order.Order;
import com.example.commerce.order.OrderRepository;
import com.example.commerce.order.OrderStatus;
import java.util.Locale;

public final class SupportOrderService {

    private final OrderRepository orders;

    public SupportOrderService(OrderRepository orders) {
        this.orders = orders;
    }

    public Order cancel(String orderId, java.time.LocalDate requestedOn) {
        Order order = orders.find(orderId).orElseThrow();
        Order cancelled = order.withStatus(OrderStatus.CANCELLED, null);
        orders.save(cancelled);
        return cancelled;
    }

    private String normalizeTicket(String ticketId) {
        return ticketId.trim().toUpperCase(Locale.ROOT);
    }
}
