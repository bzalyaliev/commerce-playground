package com.example.commerce.dispatch;

import com.example.commerce.catalog.Category;
import com.example.commerce.customer.Membership;
import com.example.commerce.fixtures.Orders;
import com.example.commerce.order.InMemoryOrderRepository;
import com.example.commerce.order.OrderStatus;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class DispatchServiceTest {

    @Test
    void savesManifestAndAuditsCreation() {
        var order = Orders.sample(Membership.BASIC, Category.STANDARD, OrderStatus.PAID);
        var orders = new InMemoryOrderRepository();
        orders.save(order);
        var warehouses = new WarehouseDirectory(List.of(new Warehouse("A", "US", 2000)));
        var planner = new DispatchPlanner(orders, warehouses, new ParcelPacker(), new CarrierRouting());
        var audited = new ArrayList<String>();
        var service = new DispatchService(planner, new InMemoryManifestRepository(),
                (id, count) -> audited.add(id + ":" + count));

        var created = service.create(new DispatchRequest("A", LocalDate.of(2026, 2, 1), List.of(order.id()), false));

        assertEquals(created, service.find(created.id()).orElseThrow());
        assertEquals(List.of(created), service.list("A"));
        assertEquals(List.of(created.id() + ":1"), audited);
    }
}
