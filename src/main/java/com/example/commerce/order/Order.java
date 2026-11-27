package com.example.commerce.order;

import com.example.commerce.customer.Customer;
import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

public record Order(String id, Customer customer, List<OrderLine> lines, OrderStatus status,
                    LocalDate createdOn, LocalDate deliveredOn) {

    public Order {
        Objects.requireNonNull(id);
        Objects.requireNonNull(customer);
        Objects.requireNonNull(status);
        Objects.requireNonNull(createdOn);
        lines = List.copyOf(lines);
        if (lines.isEmpty()) {
            throw new IllegalArgumentException("Order must contain at least one line");
        }
        if (status == OrderStatus.DELIVERED && deliveredOn == null) {
            throw new IllegalArgumentException("Delivery date required");
        }
    }

    public long subtotalCents() {
        return lines.stream().mapToLong(OrderLine::totalCents).reduce(0, Math::addExact);
    }

    public Order withStatus(OrderStatus next, LocalDate deliveryDate) {
        return new Order(id, customer, lines, next, createdOn, deliveryDate);
    }
}
