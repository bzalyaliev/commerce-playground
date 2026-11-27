package com.example.commerce.exchange;

import com.example.commerce.catalog.Catalog;
import com.example.commerce.catalog.Category;
import com.example.commerce.customer.Membership;
import com.example.commerce.fixtures.Orders;
import com.example.commerce.order.InMemoryOrderRepository;
import com.example.commerce.order.OrderStatus;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ExchangeServiceTest {

    @Test
    void rejectsUnknownReplacementSku() {
        var order = Orders.sample(Membership.BASIC, Category.STANDARD, OrderStatus.DELIVERED);
        var repository = new InMemoryOrderRepository();
        repository.save(order);
        var service = new ExchangeService(repository, new Catalog(List.of()), new ExchangeEligibility());

        assertEquals(ExchangeOutcome.INVALID_SKU,
                service.request(new ExchangeRequest(order.id(), "missing", order.deliveredOn())));
    }
}
