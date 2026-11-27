package com.example.commerce.dispatch;

import com.example.commerce.catalog.Category;
import com.example.commerce.customer.Membership;
import com.example.commerce.fixtures.Orders;
import com.example.commerce.order.InMemoryOrderRepository;
import com.example.commerce.order.OrderStatus;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class DispatchPlannerTest {

    @Test
    void includesPaidOrderAndReportsMissingOrder() {
        var order = Orders.sample(Membership.BASIC, Category.STANDARD, OrderStatus.PAID);
        var repository = new InMemoryOrderRepository();
        repository.save(order);
        var warehouses = new WarehouseDirectory(List.of(new Warehouse("A", "US", 750)));
        var planner = new DispatchPlanner(repository, warehouses, new ParcelPacker(), new CarrierRouting());
        var request = new DispatchRequest("A", LocalDate.of(2026, 2, 1), List.of(order.id(), "missing"), false);

        var manifest = planner.plan(request);

        assertEquals(2, manifest.parcelCount());
        assertEquals(1000, manifest.totalWeightGrams());
        assertEquals(List.of(new DispatchRejection("missing", DispatchRejection.Reason.UNKNOWN_ORDER)),
                manifest.rejections());
    }
}
