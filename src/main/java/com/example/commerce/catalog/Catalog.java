package com.example.commerce.catalog;

import java.util.Collection;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public final class Catalog {

    private final Map<String, Product> products;

    public Catalog(Collection<Product> products) {
        this.products = products.stream()
                .collect(Collectors.toUnmodifiableMap(Product::sku, Function.identity()));
    }

    public Product require(String sku) {
        Product product = products.get(sku);
        if (product == null) {
            throw new IllegalArgumentException("Unknown SKU: " + sku);
        }
        return product;
    }

    public Collection<Product> all() {
        return products.values();
    }
}
