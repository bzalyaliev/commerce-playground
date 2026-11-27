package com.example.commerce.exchange;

import java.time.LocalDate;
import java.util.Objects;

public record ExchangeRequest(String orderId, String replacementSku, LocalDate requestedOn) {

    public ExchangeRequest {
        Objects.requireNonNull(orderId);
        Objects.requireNonNull(replacementSku);
        Objects.requireNonNull(requestedOn);
    }
}
