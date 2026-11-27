package com.example.commerce.exchange;

import com.example.commerce.catalog.Category;
import com.example.commerce.order.Order;
import com.example.commerce.order.OrderStatus;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Set;

public final class ExchangeEligibility {

    private static final Set<Category> BLOCKED = Set.of(Category.PERSONALIZED, Category.PERISHABLE);

    public ExchangeOutcome evaluate(Order order, LocalDate requestedOn) {
        if (order.status() != OrderStatus.DELIVERED) {
            return ExchangeOutcome.NOT_DELIVERED;
        }
        if (order.lines().stream().map(line -> line.product().category()).anyMatch(BLOCKED::contains)) {
            return ExchangeOutcome.NON_RETURNABLE;
        }
        int allowedDays = switch (order.customer().membership()) {
            case PREMIUM -> 30;
            case PLUS -> 21;
            case BASIC -> 14;
        };
        long elapsed = ChronoUnit.DAYS.between(order.deliveredOn(), requestedOn);
        if (elapsed < 0 || elapsed > allowedDays) {
            return ExchangeOutcome.WINDOW_CLOSED;
        }
        return ExchangeOutcome.ACCEPTED;
    }
}
