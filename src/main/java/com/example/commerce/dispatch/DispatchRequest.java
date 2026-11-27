package com.example.commerce.dispatch;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

public record DispatchRequest(String warehouseCode, LocalDate dispatchDate, List<String> orderIds,
                              boolean expedited) {

    public DispatchRequest {
        Objects.requireNonNull(warehouseCode);
        Objects.requireNonNull(dispatchDate);
        orderIds = List.copyOf(orderIds);
        if (orderIds.isEmpty() || orderIds.stream().distinct().count() != orderIds.size()) {
            throw new IllegalArgumentException("Supply distinct order IDs");
        }
    }
}
