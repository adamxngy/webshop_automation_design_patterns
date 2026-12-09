package com.na.automation.core.utils;

import java.math.BigDecimal;

public final class PriceUtils {
    private PriceUtils() {
    }

    public static BigDecimal parsePrice(String price) {
        String numericPrice = price.replaceAll("[^0-9.]", "");
        return new BigDecimal(numericPrice);
    }
}
