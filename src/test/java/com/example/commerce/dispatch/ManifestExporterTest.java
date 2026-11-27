package com.example.commerce.dispatch;

import java.io.StringWriter;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ManifestExporterTest {

    @Test
    void quotesFieldsContainingCommasAndQuotes() throws Exception {
        var parcel = new Parcel("parcel,1", "order\"1", List.of(new ParcelItem("sku", 1, 200)));
        var shipment = new Shipment(parcel, Carrier.POSTAL, "US");
        var manifest = new DispatchManifest("m", "A", LocalDate.of(2026, 2, 1), List.of(shipment), List.of());
        var writer = new StringWriter();

        new ManifestExporter().write(manifest, writer);

        assertEquals("parcel_id,order_id,carrier,country,weight_grams\n"
                + "\"parcel,1\",\"order\"\"1\",POSTAL,US,200\n", writer.toString());
    }
}
