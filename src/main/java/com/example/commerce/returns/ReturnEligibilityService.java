package com.example.commerce.returns;

import com.example.commerce.order.Order;
import com.example.commerce.order.OrderStatus;
import java.time.LocalDate;

public final class ReturnEligibilityService {

    private final MerchandiseAcceptance acceptance;

    public ReturnEligibilityService(MerchandiseAcceptance acceptance) {
        this.acceptance = acceptance;
    }

    public ReturnDecision assess(Order order, LocalDate requestedOn) {
        if (order.status() != OrderStatus.DELIVERED) {
            return ReturnDecision.NOT_DELIVERED;
        }
        return acceptance.assess(order, requestedOn);
    }
}
