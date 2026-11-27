package com.example.commerce.pricing;

import com.example.commerce.catalog.Category;
import com.example.commerce.customer.Membership;
import com.example.commerce.fixtures.Orders;
import com.example.commerce.order.OrderStatus;
import com.example.commerce.shipping.ShippingRate;
import com.example.commerce.shipping.ShippingZoneResolver;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class InvoicePreviewTest {

    @Test
    void previewsTotalWithDiscountAndShipping() {
        var pricing = new CheckoutPricing(new MembershipDiscount(), new ShippingRate(), new ShippingZoneResolver());
        var preview = new InvoicePreview(pricing);
        var order = Orders.sample(Membership.PREMIUM, Category.STANDARD, OrderStatus.PAID);

        assertEquals(new BigDecimal("42.19"), preview.totalAmount(order));
    }
}
