package com.example.commerce.dispatch;

import com.example.commerce.catalog.Category;
import com.example.commerce.customer.Membership;
import com.example.commerce.fixtures.Orders;
import com.example.commerce.order.OrderStatus;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ParcelPackerTest {

    private final ParcelPacker packer = new ParcelPacker();

    @Test
    void splitsItemsAcrossParcelsWithoutLosingUnits() {
        var order = Orders.sample(Membership.BASIC, Category.STANDARD, OrderStatus.PAID);
        var parcels = packer.pack(order, new Warehouse("A", "US", 750));
        assertEquals(2, parcels.size());
        assertEquals(1000, parcels.stream().mapToInt(Parcel::weightGrams).sum());
        assertTrue(parcels.stream().allMatch(parcel -> parcel.weightGrams() <= 750));
        assertEquals(2, parcels.stream().flatMap(parcel -> parcel.items().stream())
                .mapToInt(ParcelItem::quantity).sum());
    }

    @Test
    void rejectsOversizedItem() {
        var order = Orders.sample(Membership.BASIC, Category.STANDARD, OrderStatus.PAID);
        assertThrows(PackingException.class, () -> packer.pack(order, new Warehouse("A", "US", 200)));
    }
}
