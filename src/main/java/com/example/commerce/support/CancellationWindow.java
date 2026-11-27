package com.example.commerce.support;

import com.example.commerce.order.Order;
import com.example.commerce.order.OrderStatus;
import java.time.LocalDate;

public final class CancellationWindow {

    public boolean allows(Order order, LocalDate requestedOn) {
        if (order.status() != OrderStatus.CREATED && order.status() != OrderStatus.PAID) {
            return false;
        }
        return !requestedOn.isBefore(order.createdOn()) && !requestedOn.isAfter(order.createdOn().plusDays(1));
    }
}
