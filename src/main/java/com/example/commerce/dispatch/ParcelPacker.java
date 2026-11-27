package com.example.commerce.dispatch;

import com.example.commerce.order.Order;
import java.util.ArrayList;
import java.util.List;

public final class ParcelPacker {

    public List<Parcel> pack(Order order, Warehouse warehouse) {
        int capacity = warehouse.maxParcelWeightGrams();
        List<Parcel> parcels = new ArrayList<>();
        List<ParcelItem> current = new ArrayList<>();
        int remaining = capacity;

        for (var line : order.lines()) {
            int weight = line.product().weightGrams();
            if (weight > capacity) {
                throw new PackingException("Oversized SKU: " + line.product().sku());
            }
            int units = line.quantity();
            while (units > 0) {
                int fitting = remaining / weight;
                if (fitting == 0) {
                    parcels.add(parcel(order, parcels.size() + 1, current));
                    current.clear();
                    remaining = capacity;
                    continue;
                }
                int take = Math.min(units, fitting);
                current.add(new ParcelItem(line.product().sku(), take, weight));
                remaining -= take * weight;
                units -= take;
            }
        }
        if (!current.isEmpty()) {
            parcels.add(parcel(order, parcels.size() + 1, current));
        }
        return List.copyOf(parcels);
    }

    private Parcel parcel(Order order, int index, List<ParcelItem> items) {
        return new Parcel(order.id() + "-" + index, order.id(), items);
    }
}
