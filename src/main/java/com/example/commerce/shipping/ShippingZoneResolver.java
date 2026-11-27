package com.example.commerce.shipping;

import java.util.Set;

public final class ShippingZoneResolver {

    private static final Set<String> REGIONAL_COUNTRIES = Set.of("CA", "MX");

    public ShippingZone resolve(String country) {
        if ("US".equals(country)) {
            return ShippingZone.DOMESTIC;
        }
        return REGIONAL_COUNTRIES.contains(country) ? ShippingZone.REGIONAL : ShippingZone.INTERNATIONAL;
    }
}
