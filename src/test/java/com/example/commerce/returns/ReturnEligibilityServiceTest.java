package com.example.commerce.returns;

import com.example.commerce.catalog.Category;
import com.example.commerce.customer.Membership;
import com.example.commerce.fixtures.Orders;
import com.example.commerce.order.OrderStatus;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ReturnEligibilityServiceTest {

    private final ReturnEligibilityService service =
            new ReturnEligibilityService(new MerchandiseAcceptance(new PostDeliveryTerms()));

    @Test
    void standardProductCanBeRefundedOnLastDayButNotTheNextDay() {
        var order = Orders.sample(Membership.BASIC, Category.STANDARD, OrderStatus.DELIVERED);
        assertEquals(ReturnDecision.ELIGIBLE, service.assess(order, order.deliveredOn().plusDays(7)));
        assertEquals(ReturnDecision.WINDOW_CLOSED, service.assess(order, order.deliveredOn().plusDays(8)));
    }

    @Test
    void electronicsProductIsExcluded() {
        var order = Orders.sample(Membership.PREMIUM, Category.ELECTRONICS, OrderStatus.DELIVERED);
        assertEquals(ReturnDecision.NON_RETURNABLE, service.assess(order, order.deliveredOn()));
    }
}
