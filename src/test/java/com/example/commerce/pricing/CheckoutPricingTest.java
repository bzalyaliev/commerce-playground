package com.example.commerce.pricing;

import com.example.commerce.catalog.Category;
import com.example.commerce.customer.Membership;
import com.example.commerce.fixtures.Orders;
import com.example.commerce.order.OrderStatus;
import com.example.commerce.shipping.ShippingRate;
import com.example.commerce.shipping.ShippingZoneResolver;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class CheckoutPricingTest {

    @Test
    void appliesPremiumDiscountAndDomesticShipping() {
        var pricing = new CheckoutPricing(new MembershipDiscount(), new ShippingRate(), new ShippingZoneResolver());
        var order = Orders.sample(Membership.PREMIUM, Category.STANDARD, OrderStatus.CREATED);
        assertEquals(new PriceQuote(4000, 280, 499, 4219), pricing.quote(order));
    }
}
