package com.example.commerce.dispatch;

import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class CarrierRoutingTest {

    private final CarrierRouting routing = new CarrierRouting();
    private final Warehouse warehouse = new Warehouse("A", "US", 20_000);

    @Test
    void usesPostalForDomesticStandardParcel() {
        assertEquals(Carrier.POSTAL, routing.select(warehouse, "US", parcel(500), false));
    }

    @Test
    void usesExpressForInternationalOrExpeditedParcel() {
        assertEquals(Carrier.EXPRESS, routing.select(warehouse, "CA", parcel(500), false));
        assertEquals(Carrier.EXPRESS, routing.select(warehouse, "US", parcel(500), true));
    }

    @Test
    void heavyParcelAlwaysUsesFreight() {
        assertEquals(Carrier.FREIGHT, routing.select(warehouse, "CA", parcel(11_000), true));
    }

    private Parcel parcel(int weight) {
        return new Parcel("parcel", "order", List.of(new ParcelItem("sku", 1, weight)));
    }
}
