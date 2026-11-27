package com.example.commerce.fixtures;

import com.example.commerce.catalog.Category;
import com.example.commerce.catalog.Product;
import com.example.commerce.customer.Customer;
import com.example.commerce.customer.Membership;
import com.example.commerce.order.Order;
import com.example.commerce.order.OrderLine;
import com.example.commerce.order.OrderStatus;
import java.time.LocalDate;
import java.util.List;

public final class Orders {

    private Orders() {
    }

    public static Order sample(Membership membership, Category category, OrderStatus status) {
        LocalDate created = LocalDate.of(2026, 1, 1);
        LocalDate delivered = status == OrderStatus.DELIVERED ? created.plusDays(2) : null;
        return new Order("order-1", new Customer("customer-1", membership, "US"),
                List.of(new OrderLine(new Product("SKU-1", "Sample", category, 2000, 500), 2)),
                status, created, delivered);
    }
}
