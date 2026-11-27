package com.example.commerce.catalog;

import java.util.Objects;

public record Product(String sku, String name, Category category, long unitPriceCents, int weightGrams) {

    public Product {
        Objects.requireNonNull(sku);
        Objects.requireNonNull(name);
        Objects.requireNonNull(category);
        if (sku.isBlank() || unitPriceCents < 0 || weightGrams <= 0) {
            throw new IllegalArgumentException("Invalid product");
        }
    }
}
