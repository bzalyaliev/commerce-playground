package com.example.commerce.dispatch;

import java.util.Objects;

public record Shipment(Parcel parcel, Carrier carrier, String destinationCountry) {

    public Shipment {
        Objects.requireNonNull(parcel);
        Objects.requireNonNull(carrier);
        Objects.requireNonNull(destinationCountry);
    }
}
