package com.gsdagustavo.model.portfolio;

import com.gsdagustavo.model.exception.InvalidDateException;
import com.gsdagustavo.model.exception.InvalidValueException;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class CreditPortfolioRechargeTest {

    @Test
    void shouldCreateRecharge() {
        LocalDateTime date = LocalDateTime.now();

        CreditPortfolioRecharge recharge = new CreditPortfolioRecharge(date, 25.0);

        assertEquals(date, recharge.getRechargedAt());
        assertEquals(25.0, recharge.getValue(), 0.001);
    }

    @Test
    void shouldRoundRechargeValue() {
        CreditPortfolioRecharge recharge = new CreditPortfolioRecharge(LocalDateTime.now(), 15.567);

        assertEquals(15.57, recharge.getValue(), 0.001);
    }

    @Test
    void shouldRejectNullDate() {
        assertThrows(InvalidDateException.class,
                () -> new CreditPortfolioRecharge(null, 10.0));
    }

    @Test
    void shouldRejectZeroValue() {
        assertThrows(InvalidValueException.class,
                () -> new CreditPortfolioRecharge(LocalDateTime.now(), 0.0));
    }

    @Test
    void shouldRejectNegativeValue() {
        assertThrows(InvalidValueException.class,
                () -> new CreditPortfolioRecharge(LocalDateTime.now(), -10.0));
    }

    @Test
    void shouldRejectValueThatRoundsToZero() {
        assertThrows(InvalidValueException.class,
                () -> new CreditPortfolioRecharge(LocalDateTime.now(), 0.004));
    }
}
