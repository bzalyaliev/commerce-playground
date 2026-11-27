package com.example.commerce.shipping;

public final class ShippingRate {

    public long calculate(ShippingZone zone, int weightGrams) {
        if (weightGrams <= 0) {
            throw new IllegalArgumentException("Weight must be positive");
        }
        long base = switch (zone) {
            case DOMESTIC -> 499;
            case REGIONAL -> 899;
            case INTERNATIONAL -> 1599;
        };
        long extraKilograms = (weightGrams - 1L) / 1000;
        return base + extraKilograms * 120;
    }
}
