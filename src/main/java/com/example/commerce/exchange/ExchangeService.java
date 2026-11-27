package com.example.commerce.exchange;

import com.example.commerce.catalog.Catalog;
import com.example.commerce.order.OrderRepository;

public final class ExchangeService {

    private final OrderRepository orders;
    private final Catalog catalog;
    private final ExchangeEligibility eligibility;

    public ExchangeService(OrderRepository orders, Catalog catalog, ExchangeEligibility eligibility) {
        this.orders = orders;
        this.catalog = catalog;
        this.eligibility = eligibility;
    }

    public ExchangeOutcome request(ExchangeRequest request) {
        var order = orders.find(request.orderId());
        if (order.isEmpty()) {
            return ExchangeOutcome.ORDER_NOT_FOUND;
        }
        try {
            catalog.require(request.replacementSku());
        } catch (IllegalArgumentException exception) {
            return ExchangeOutcome.INVALID_SKU;
        }
        return eligibility.evaluate(order.orElseThrow(), request.requestedOn());
    }
}
