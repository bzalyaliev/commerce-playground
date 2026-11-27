package com.example.commerce.dispatch;

import java.util.Objects;

public final class CarrierRouting {

    public Carrier select(Warehouse warehouse, String destination, Parcel parcel, boolean expedited) {
        Objects.requireNonNull(destination);
        if (parcel.weightGrams() > 10_000) {
            return Carrier.FREIGHT;
        }
        if (expedited || !warehouse.country().equals(destination)) {
            return Carrier.EXPRESS;
        }
        return Carrier.POSTAL;
    }
}
