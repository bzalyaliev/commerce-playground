package com.example.commerce.order;

import java.util.List;
import java.util.Optional;

public interface OrderRepository {

    Optional<Order> find(String id);

    List<Order> findByCustomer(String customerId);

    void save(Order order);
}
