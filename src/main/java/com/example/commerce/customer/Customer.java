package com.example.commerce.customer;

import java.util.Objects;

public record Customer(String id, Membership membership, String country) {

    public Customer {
        Objects.requireNonNull(id);
        Objects.requireNonNull(membership);
        Objects.requireNonNull(country);
        if (id.isBlank() || country.length() != 2) {
            throw new IllegalArgumentException("Invalid customer");
        }
    }
}
