package com.example.commerce.order;

import com.example.commerce.catalog.Product;
import java.util.Objects;

public record OrderLine(Product product, int quantity) {

    public OrderLine {
        Objects.requireNonNull(product);
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
    }

    public long totalCents() {
        return Math.multiplyExact(product.unitPriceCents(), quantity);
    }
}
