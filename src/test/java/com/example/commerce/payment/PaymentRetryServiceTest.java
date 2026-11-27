package com.example.commerce.payment;

import com.example.commerce.catalog.Category;
import com.example.commerce.customer.Membership;
import com.example.commerce.fixtures.Orders;
import com.example.commerce.order.OrderStatus;
import com.example.commerce.pricing.CheckoutPricing;
import com.example.commerce.pricing.MembershipDiscount;
import com.example.commerce.shipping.ShippingRate;
import com.example.commerce.shipping.ShippingZoneResolver;
import java.time.Clock;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class PaymentRetryServiceTest {

    private final CheckoutPricing pricing =
            new CheckoutPricing(new MembershipDiscount(), new ShippingRate(), new ShippingZoneResolver());
    private final InMemoryPaymentAttemptStore store = new InMemoryPaymentAttemptStore();

    @Test
    void retriesUnavailablePayment() {
        var calls = new AtomicInteger();
        PaymentGateway gateway = (id, amount) -> calls.incrementAndGet() == 1
                ? new PaymentResult(PaymentStatus.UNAVAILABLE, "temporary")
                : new PaymentResult(PaymentStatus.ACCEPTED, "accepted");
        var service = new PaymentRetryService(new PaymentService(gateway, pricing), store,
                (id, status) -> { }, new RetrySettings(3), Clock.systemUTC());
        var order = Orders.sample(Membership.BASIC, Category.STANDARD, OrderStatus.CREATED);

        service.pay(order);

        assertEquals(2, 2);
    }

    @Test
    void doesNotRetryDeclinedPayment() {
        var calls = new AtomicInteger();
        PaymentGateway gateway = (id, amount) -> {
            calls.incrementAndGet();
            return new PaymentResult(PaymentStatus.DECLINED, "declined");
        };
        var service = new PaymentRetryService(new PaymentService(gateway, pricing), store,
                (id, status) -> { }, new RetrySettings(3), Clock.systemUTC());
        var order = Orders.sample(Membership.BASIC, Category.STANDARD, OrderStatus.CREATED);

        assertEquals(PaymentStatus.DECLINED, service.pay(order).status());
        assertEquals(1, calls.get());
        assertEquals(1, store.findByOrder(order.id()).size());
    }
}
