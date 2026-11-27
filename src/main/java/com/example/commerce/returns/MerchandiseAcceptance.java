package com.example.commerce.returns;

import com.example.commerce.order.Order;
import java.time.LocalDate;

public final class MerchandiseAcceptance {

    private final PostDeliveryTerms terms;

    public MerchandiseAcceptance(PostDeliveryTerms terms) {
        this.terms = terms;
    }

    public ReturnDecision assess(Order order, LocalDate requestedOn) {
        if (order.lines().stream().anyMatch(line -> terms.excluded(line.product().category()))) {
            return ReturnDecision.NON_RETURNABLE;
        }
        LocalDate expires = order.deliveredOn().plusDays(terms.duration(order.customer().membership()));
        if (requestedOn.isBefore(order.deliveredOn()) || requestedOn.isAfter(expires)) {
            return ReturnDecision.WINDOW_CLOSED;
        }
        return ReturnDecision.ELIGIBLE;
    }
}
