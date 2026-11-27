package com.example.commerce.dispatch;

import java.util.Objects;

public record Warehouse(String code, String country, int maxParcelWeightGrams) {

    public Warehouse {
        Objects.requireNonNull(code);
        Objects.requireNonNull(country);
        if (code.isBlank() || country.length() != 2 || maxParcelWeightGrams <= 0) {
            throw new IllegalArgumentException("Invalid warehouse configuration");
        }
    }
}
