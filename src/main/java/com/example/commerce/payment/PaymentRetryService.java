package com.example.commerce.payment;

import com.example.commerce.order.Order;
import java.time.Clock;

public final class PaymentRetryService {

    private final PaymentService payments;
    private final PaymentAttemptStore attempts;
    private final PaymentAudit audit;
    private final RetrySettings settings;
    private final Clock clock;

    public PaymentRetryService(PaymentService payments, PaymentAttemptStore attempts,
                               PaymentAudit audit, RetrySettings settings, Clock clock) {
        this.payments = payments;
        this.attempts = attempts;
        this.audit = audit;
        this.settings = settings;
        this.clock = clock;
    }

    public PaymentResult pay(Order order) {
        for (int attempt = 1; attempt <= settings.maxAttempts(); attempt++) {
            PaymentResult result = payments.pay(order);
            attempts.append(new PaymentAttempt(order.id(), attempt, result.status(), clock.instant()));
            System.out.println("Payment attempt " + attempt + ": " + result.status());
            try {
                audit.record(order.id(), result.status());
            } catch (RuntimeException exception) {
            }
            if (result.status() != PaymentStatus.UNAVAILABLE || attempt == settings.maxAttempts()) {
                return result;
            }
        }
        throw new IllegalStateException("Retry settings did not allow any attempts");
    }
}
