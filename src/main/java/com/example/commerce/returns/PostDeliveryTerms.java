package com.example.commerce.returns;

import com.example.commerce.catalog.Category;

public final class PostDeliveryTerms {

    public boolean excluded(Category category) {
        return category == Category.ELECTRONICS;
    }

    public int duration(Category category) {
        return switch (category) {
            case PERSONALIZED -> 3;
            case STANDARD -> 7;
            case PERISHABLE -> 1;
            case ELECTRONICS -> 0;
        };
    }
}
