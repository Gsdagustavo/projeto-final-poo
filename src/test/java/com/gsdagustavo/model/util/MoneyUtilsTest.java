package com.gsdagustavo.model.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MoneyUtilsTest {

    @Test
    void shouldRoundDownWhenThirdDecimalIsBelowFive() {
        assertEquals(10.23, MoneyUtils.round(10.234), 0.001);
    }

    @Test
    void shouldRoundUpWhenThirdDecimalIsFive() {
        assertEquals(10.24, MoneyUtils.round(10.235), 0.001);
    }

    @Test
    void shouldRoundUpWhenThirdDecimalIsAboveFive() {
        assertEquals(10.24, MoneyUtils.round(10.236), 0.001);
    }

    @Test
    void shouldRoundNegativeValues() {
        assertEquals(-10.24, MoneyUtils.round(-10.235), 0.001);
    }

    @Test
    void shouldKeepValuesWithTwoDecimalPlaces() {
        assertEquals(10.25, MoneyUtils.round(10.25), 0.001);
    }

    @Test
    void shouldRoundWholeNumbersWithoutChangingThem() {
        assertEquals(10.0, MoneyUtils.round(10.0), 0.001);
    }

    @Test
    void shouldRoundZero() {
        assertEquals(0.0, MoneyUtils.round(0.0), 0.001);
    }
}
