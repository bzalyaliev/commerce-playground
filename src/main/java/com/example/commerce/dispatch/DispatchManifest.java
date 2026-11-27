package com.example.commerce.dispatch;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

public record DispatchManifest(String id, String warehouseCode, LocalDate dispatchDate,
                               List<Shipment> shipments, List<DispatchRejection> rejections) {

    public DispatchManifest {
        Objects.requireNonNull(id);
        Objects.requireNonNull(warehouseCode);
        Objects.requireNonNull(dispatchDate);
        shipments = List.copyOf(shipments);
        rejections = List.copyOf(rejections);
    }

    public int parcelCount() {
        return shipments.size();
    }

    public long totalWeightGrams() {
        return shipments.stream().mapToLong(shipment -> shipment.parcel().weightGrams()).sum();
    }
}
