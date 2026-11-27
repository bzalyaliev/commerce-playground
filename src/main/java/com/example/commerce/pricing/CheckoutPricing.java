package com.example.commerce.pricing;

import com.example.commerce.order.Order;
import com.example.commerce.shipping.ShippingRate;
import com.example.commerce.shipping.ShippingZoneResolver;

public final class CheckoutPricing {

    private final MembershipDiscount discounts;
    private final ShippingRate shipping;
    private final ShippingZoneResolver zones;

    public CheckoutPricing(MembershipDiscount discounts, ShippingRate shipping, ShippingZoneResolver zones) {
        this.discounts = discounts;
        this.shipping = shipping;
        this.zones = zones;
    }

    public PriceQuote quote(Order order) {
        long subtotal = order.subtotalCents();
        long discount = discounts.calculate(subtotal, order.customer().membership());
        int weight = order.lines().stream()
                .mapToInt(line -> Math.multiplyExact(line.product().weightGrams(), line.quantity()))
                .reduce(0, Math::addExact);
        long delivery = shipping.calculate(zones.resolve(order.customer().country()), weight);
        return new PriceQuote(subtotal, discount, delivery, Math.addExact(subtotal - discount, delivery));
    }
}
