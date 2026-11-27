package com.example.commerce.pricing;

import com.example.commerce.customer.Membership;

public final class MembershipDiscount {

    public long calculate(long subtotalCents, Membership membership) {
        if (subtotalCents < 0) {
            throw new IllegalArgumentException("Negative subtotal");
        }
        int percentage = switch (membership) {
            case BASIC -> 0;
            case PLUS -> 3;
            case PREMIUM -> 7;
        };
        return Math.multiplyExact(subtotalCents, percentage) / 100;
    }
}
