package com.example.commerce.payment;

import java.time.Instant;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PaymentHistoryTest {

    @Test
    void returnsLatestAttemptForRequestedOrder() {
        var store = new InMemoryPaymentAttemptStore();
        store.append(new PaymentAttempt("a", 1, PaymentStatus.UNAVAILABLE, Instant.EPOCH));
        store.append(new PaymentAttempt("b", 1, PaymentStatus.DECLINED, Instant.EPOCH));
        store.append(new PaymentAttempt("a", 2, PaymentStatus.ACCEPTED, Instant.EPOCH));
        var history = new PaymentHistory(store);

        assertEquals(2, history.attempts("a").size());
        assertEquals(PaymentStatus.ACCEPTED, history.latestStatus("a").orElseThrow());
        assertTrue(history.latestStatus("missing").isEmpty());
    }
}
