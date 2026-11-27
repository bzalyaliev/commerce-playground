package com.example.commerce.dispatch;

import java.io.IOException;
import java.io.Writer;
import java.util.List;

public final class ManifestExporter {

    public void write(DispatchManifest manifest, Writer destination) throws IOException {
        destination.write("parcel_id,order_id,carrier,country,weight_grams\n");
        for (Shipment shipment : manifest.shipments()) {
            Parcel parcel = shipment.parcel();
            List<String> fields = List.of(parcel.id(), parcel.orderId(), shipment.carrier().name(),
                    shipment.destinationCountry(), Integer.toString(parcel.weightGrams()));
            destination.write(String.join(",", fields.stream().map(this::escape).toList()));
            destination.write("\n");
        }
        destination.flush();
    }

    private String escape(String value) {
        if (value.contains(",") || value.contains("\"") || value.contains("\n") || value.contains("\r")) {
            return "\"" + value.replace("\"", "\"\"") + "\"";
        }
        return value;
    }
}
