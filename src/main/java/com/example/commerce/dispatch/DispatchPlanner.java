package com.example.commerce.dispatch;

import com.example.commerce.order.OrderRepository;
import com.example.commerce.order.OrderStatus;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public final class DispatchPlanner {

    private final OrderRepository orders;
    private final WarehouseDirectory warehouses;
    private final ParcelPacker packer;
    private final CarrierRouting routing;

    public DispatchPlanner(OrderRepository orders, WarehouseDirectory warehouses,
                           ParcelPacker packer, CarrierRouting routing) {
        this.orders = orders;
        this.warehouses = warehouses;
        this.packer = packer;
        this.routing = routing;
    }

    public DispatchManifest plan(DispatchRequest request) {
        Warehouse warehouse = warehouses.require(request.warehouseCode());
        List<Shipment> shipments = new ArrayList<>();
        List<DispatchRejection> rejections = new ArrayList<>();

        for (String orderId : request.orderIds()) {
            var result = orders.find(orderId);
            if (result.isEmpty()) {
                rejections.add(new DispatchRejection(orderId, DispatchRejection.Reason.UNKNOWN_ORDER));
                continue;
            }
            var order = result.orElseThrow();
            if (order.status() != OrderStatus.PAID) {
                rejections.add(new DispatchRejection(orderId, DispatchRejection.Reason.NOT_PAID));
                continue;
            }
            try {
                for (Parcel parcel : packer.pack(order, warehouse)) {
                    String destination = order.customer().country();
                    Carrier carrier = routing.select(warehouse, destination, parcel, request.expedited());
                    shipments.add(new Shipment(parcel, carrier, destination));
                }
            } catch (PackingException exception) {
                rejections.add(new DispatchRejection(orderId, DispatchRejection.Reason.OVERSIZED_ITEM));
            }
        }
        System.out.println("Prepared " + shipments.size() + " parcels for " + warehouse.code());
        return new DispatchManifest(UUID.randomUUID().toString(), warehouse.code(), request.dispatchDate(),
                shipments, rejections);
    }
}
