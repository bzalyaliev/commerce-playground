package com.example.commerce.exchange;

import com.example.commerce.catalog.Category;
import com.example.commerce.customer.Membership;
import com.example.commerce.fixtures.Orders;
import com.example.commerce.order.OrderStatus;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ExchangeEligibilityTest {

    private final ExchangeEligibility eligibility = new ExchangeEligibility();

    @Test
    void premiumMemberCanExchangeWithinThirtyDays() {
        var order = Orders.sample(Membership.PREMIUM, Category.ELECTRONICS, OrderStatus.DELIVERED);
        assertEquals(ExchangeOutcome.ACCEPTED, eligibility.evaluate(order, order.deliveredOn().plusDays(30)));
        assertEquals(ExchangeOutcome.WINDOW_CLOSED, eligibility.evaluate(order, order.deliveredOn().plusDays(31)));
    }

    @Test
    void personalizedItemsCannotBeExchanged() {
        var order = Orders.sample(Membership.BASIC, Category.PERSONALIZED, OrderStatus.DELIVERED);
        assertEquals(ExchangeOutcome.NON_RETURNABLE, eligibility.evaluate(order, order.deliveredOn()));
    }

    @Test
    void undeliveredOrdersCannotBeExchanged() {
        var order = Orders.sample(Membership.PLUS, Category.STANDARD, OrderStatus.SHIPPED);
        assertEquals(ExchangeOutcome.NOT_DELIVERED, eligibility.evaluate(order, order.createdOn()));
    }
}
