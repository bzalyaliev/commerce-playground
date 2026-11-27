package com.example.commerce.customer;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public final class CustomerDirectory {

    private final Map<String, Customer> customers = new ConcurrentHashMap<>();

    public void save(Customer customer) {
        customers.put(customer.id(), customer);
    }

    public Optional<Customer> find(String id) {
        return Optional.ofNullable(customers.get(id));
    }
}
