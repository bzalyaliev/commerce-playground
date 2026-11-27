package com.example.commerce.inventory;

import java.util.HashMap;
import java.util.Map;

public final class StockLedger {

    private final Map<String, Integer> available = new HashMap<>();

    public synchronized void add(String sku, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        available.merge(sku, quantity, Math::addExact);
    }

    public synchronized boolean reserve(Map<String, Integer> quantities) {
        if (quantities.values().stream().anyMatch(quantity -> quantity <= 0)) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        boolean sufficient = quantities.entrySet().stream()
                .allMatch(entry -> available.getOrDefault(entry.getKey(), 0) >= entry.getValue());
        if (!sufficient) {
            return false;
        }
        quantities.forEach((sku, quantity) -> available.compute(sku, (key, value) -> value - quantity));
        return true;
    }

    public synchronized int available(String sku) {
        return available.getOrDefault(sku, 0);
    }
}
