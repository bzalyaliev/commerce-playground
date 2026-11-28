package com.example.commerce.support;

import com.example.commerce.catalog.Category;
import com.example.commerce.customer.Membership;
import com.example.commerce.fixtures.Orders;
import com.example.commerce.order.InMemoryOrderRepository;
import com.example.commerce.order.OrderStatus;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SupportOrderServiceTest {

    @Test
    void cancelsPaidOrderAndPersistsStatus() {
        var repository = new InMemoryOrderRepository();
        var order = Orders.sample(Membership.BASIC, Category.STANDARD, OrderStatus.PAID);
        repository.save(order);
        var service = new SupportOrderService(repository);

        var result = service.cancel(order.id(), LocalDate.of(2026, 1, 2));

        assertEquals(OrderStatus.CANCELLED, result.status());
        assertEquals(result, repository.find(order.id()).orElseThrow());
    }

    @Test
    void refusesToCancelShippedOrder() {
        var repository = new InMemoryOrderRepository();
        var order = Orders.sample(Membership.BASIC, Category.STANDARD, OrderStatus.SHIPPED);
        repository.save(order);
        var service = new SupportOrderService(repository);

        assertThrows(IllegalStateException.class,
                () -> service.cancel(order.id(), LocalDate.of(2026, 1, 2)));
        assertEquals(OrderStatus.SHIPPED, repository.find(order.id()).orElseThrow().status());
    }
}
