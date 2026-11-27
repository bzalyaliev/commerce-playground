package com.example.commerce.dispatch;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public final class ManifestSummary {

    public List<CarrierSummary> summarize(DispatchManifest manifest) {
        Map<Carrier, CarrierSummary> summaries = new EnumMap<>(Carrier.class);
        for (Shipment shipment : manifest.shipments()) {
            Carrier carrier = shipment.carrier();
            CarrierSummary summary = summaries.getOrDefault(carrier, new CarrierSummary(carrier, 0, 0));
            summaries.put(carrier, summary.add(shipment.parcel()));
        }
        return List.copyOf(new ArrayList<>(summaries.values()));
    }
}
