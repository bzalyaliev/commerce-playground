package com.example.commerce.returns;

import com.example.commerce.catalog.Category;
import com.example.commerce.customer.Membership;

public final class PostDeliveryTerms {

    public boolean excluded(Category category) {
        return switch (category) {
            case PERSONALIZED, PERISHABLE -> true;
            case STANDARD, ELECTRONICS -> false;
        };
    }

    public int duration(Membership membership) {
        return switch (membership) {
            case BASIC -> 14;
            case PLUS -> 21;
            case PREMIUM -> 30;
        };
    }
}
