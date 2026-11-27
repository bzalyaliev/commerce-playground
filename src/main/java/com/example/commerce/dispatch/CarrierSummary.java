package com.example.commerce.dispatch;

public record CarrierSummary(Carrier carrier, long parcelCount, long weightGrams) {

    public CarrierSummary add(Parcel parcel) {
        return new CarrierSummary(carrier, parcelCount + 1, weightGrams + parcel.weightGrams());
    }
}
