package com.example.commerce.dispatch;

import java.util.Objects;
import java.util.logging.Logger;

public final class ZonalDispatchAudit implements DispatchAudit {

    private static final Logger LOGGER = Logger.getLogger(ZonalDispatchAudit.class.getName());

    private final String warehouseRegion;

    public ZonalDispatchAudit(String warehouseRegion) {
        this.warehouseRegion = Objects.requireNonNull(warehouseRegion);
    }

    @Override
    public void manifestCreated(String manifestId, int parcelCount) {
        LOGGER.info(() -> "Manifest " + manifestId + " created in " + warehouseRegion);
        System.out.println("Dispatch parcels: " + parcelCount);
    }
}
