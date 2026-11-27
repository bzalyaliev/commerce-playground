package com.example.commerce.pricing;

public record PriceQuote(long subtotalCents, long discountCents, long shippingCents, long totalCents) {
}
