package com.example.commerce.support;

import com.example.commerce.catalog.Category;
import java.time.LocalDate;

public final class WarrantyWindow {

    public boolean covers(Category category, LocalDate deliveredOn, LocalDate claimOn) {
        long days = switch (category) {
            case ELECTRONICS -> 365;
            case STANDARD -> 90;
            case PERSONALIZED, PERISHABLE -> 0;
        };
        return days > 0 && !claimOn.isBefore(deliveredOn) && !claimOn.isAfter(deliveredOn.plusDays(days));
    }
}
