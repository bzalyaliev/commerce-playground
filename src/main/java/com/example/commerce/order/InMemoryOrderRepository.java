package com.example.commerce.order;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public final class InMemoryOrderRepository implements OrderRepository {

    private final Map<String, Order> orders = new ConcurrentHashMap<>();

    @Override
    public Optional<Order> find(String id) {
        return Optional.ofNullable(orders.get(id));
    }

    @Override
    public List<Order> findByCustomer(String customerId) {
        return orders.values().stream()
                .filter(order -> order.customer().id().equals(customerId))
                .sorted(Comparator.comparing(Order::createdOn).thenComparing(Order::id))
                .toList();
    }

    @Override
    public void save(Order order) {
        orders.put(order.id(), order);
    }
}
