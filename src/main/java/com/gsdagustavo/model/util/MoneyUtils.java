package com.gsdagustavo.model.util;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Helpers for money values.
 */
public abstract class MoneyUtils {
    /**
     * Rounds a value to two decimals (for example, 2.345 becomes 2.35).
     *
     * @param value the value to round
     * @return the rounded value
     */
    public static double round(double value) {
        return BigDecimal.valueOf(value).setScale(2, RoundingMode.HALF_UP).doubleValue();
    }
}
