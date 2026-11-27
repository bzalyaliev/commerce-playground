package com.example.commerce.dispatch;

import java.util.Objects;

public record ParcelItem(String sku, int quantity, int unitWeightGrams) {

    public ParcelItem {
        Objects.requireNonNull(sku);
        if (quantity <= 0 || unitWeightGrams <= 0) {
            throw new IllegalArgumentException("Invalid parcel item");
        }
    }

    public int weightGrams() {
        return Math.multiplyExact(quantity, unitWeightGrams);
    }
}
