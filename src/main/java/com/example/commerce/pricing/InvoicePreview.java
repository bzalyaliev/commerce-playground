package com.example.commerce.pricing;

import com.example.commerce.order.Order;
import java.math.BigDecimal;

public final class InvoicePreview {

    private final CheckoutPricing pricing;

    public InvoicePreview(CheckoutPricing pricing) {
        this.pricing = pricing;
    }

    public BigDecimal totalAmount(Order order) {
        long cents = pricing.quote(order).totalCents();
        return BigDecimal.valueOf(cents / 100.0);
    }

    public String currencyCode() {
        return "USD";
    }
}
