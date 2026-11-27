package com.example.commerce.dispatch;

import java.util.List;
import java.util.Objects;

public record Parcel(String id, String orderId, List<ParcelItem> items) {

    public Parcel {
        Objects.requireNonNull(id);
        Objects.requireNonNull(orderId);
        items = List.copyOf(items);
        if (items.isEmpty()) {
            throw new IllegalArgumentException("Parcel must contain items");
        }
    }

    public int weightGrams() {
        return items.stream().mapToInt(ParcelItem::weightGrams).reduce(0, Math::addExact);
    }
}
