package com.example.commerce.dispatch;

import java.util.Collection;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public final class WarehouseDirectory {

    private final Map<String, Warehouse> warehouses;

    public WarehouseDirectory(Collection<Warehouse> warehouses) {
        this.warehouses = warehouses.stream()
                .collect(Collectors.toUnmodifiableMap(Warehouse::code, Function.identity()));
    }

    public Warehouse require(String code) {
        Warehouse warehouse = warehouses.get(code);
        if (warehouse == null) {
            throw new IllegalArgumentException("Unknown warehouse: " + code);
        }
        return warehouse;
    }
}
