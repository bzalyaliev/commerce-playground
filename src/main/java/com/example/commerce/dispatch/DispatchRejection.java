package com.example.commerce.dispatch;

public record DispatchRejection(String orderId, Reason reason) {

    public enum Reason {
        UNKNOWN_ORDER, NOT_PAID, OVERSIZED_ITEM
    }
}
