package com.example.commerce.dispatch;

import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ManifestSummaryTest {

    @Test
    void aggregatesWeightAndCountByCarrier() {
        var manifest = new DispatchManifest("m", "A", LocalDate.of(2026, 2, 1), List.of(
                shipment("1", Carrier.POSTAL, 400), shipment("2", Carrier.POSTAL, 600),
                shipment("3", Carrier.EXPRESS, 200)), List.of());

        assertEquals(List.of(new CarrierSummary(Carrier.POSTAL, 2, 1000),
                new CarrierSummary(Carrier.EXPRESS, 1, 200)), new ManifestSummary().summarize(manifest));
    }

    private Shipment shipment(String id, Carrier carrier, int weight) {
        return new Shipment(new Parcel(id, "order", List.of(new ParcelItem("sku", 1, weight))), carrier, "US");
    }
}
