package com.example.commerce.inventory;

import com.example.commerce.order.Order;
import java.util.HashMap;
import java.util.Map;

public final class ReservationService {

    private final StockLedger ledger;

    public ReservationService(StockLedger ledger) {
        this.ledger = ledger;
    }

    public boolean reserve(Order order) {
        Map<String, Integer> quantities = new HashMap<>();
        order.lines().forEach(line -> quantities.merge(line.product().sku(), line.quantity(), Math::addExact));
        return ledger.reserve(quantities);
    }
}
