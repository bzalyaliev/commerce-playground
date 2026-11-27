package com.example.commerce.inventory;

import java.util.Map;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StockLedgerTest {

    @Test
    void failedReservationDoesNotPartiallyReduceStock() {
        var ledger = new StockLedger();
        ledger.add("A", 3);
        ledger.add("B", 1);
        assertFalse(ledger.reserve(Map.of("A", 2, "B", 2)));
        assertEquals(3, ledger.available("A"));
        assertEquals(1, ledger.available("B"));
    }
}
