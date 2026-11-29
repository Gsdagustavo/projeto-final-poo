package com.gsdagustavo.model.portfolio;

import com.gsdagustavo.model.exception.InvalidDateException;
import com.gsdagustavo.model.exception.InvalidValueException;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class CreditPortfolioTest {

    @Test
    void shouldStartWithZeroBalance() {
        CreditPortfolio portfolio = new CreditPortfolio();

        assertEquals(0.0, portfolio.getBalance(), 0.001);
    }

    @Test
    void shouldRechargePortfolio() {
        CreditPortfolio portfolio = new CreditPortfolio();

        portfolio.recharge(LocalDateTime.now(), 50.0);

        assertEquals(50.0, portfolio.getBalance(), 0.001);
    }

    @Test
    void shouldRoundRechargeValue() {
        CreditPortfolio portfolio = new CreditPortfolio();

        portfolio.recharge(LocalDateTime.now(), 10.567);

        assertEquals(10.57, portfolio.getBalance(), 0.001);
    }

    @Test
    void shouldRejectRechargeWithZeroValue() {
        CreditPortfolio portfolio = new CreditPortfolio();

        assertThrows(InvalidValueException.class,
                () -> portfolio.recharge(LocalDateTime.now(), 0.0));
    }

    @Test
    void shouldRejectRechargeWithNegativeValue() {
        CreditPortfolio portfolio = new CreditPortfolio();

        assertThrows(InvalidValueException.class,
                () -> portfolio.recharge(LocalDateTime.now(), -10.0));
    }

    @Test
    void shouldRejectRechargeWithNullDate() {
        CreditPortfolio portfolio = new CreditPortfolio();

        assertThrows(InvalidDateException.class,
                () -> portfolio.recharge(null, 10.0));
    }

    @Test
    void shouldDebitPortfolio() {
        CreditPortfolio portfolio = new CreditPortfolio();

        portfolio.recharge(LocalDateTime.now(), 50.0);
        portfolio.debit(20.0);

        assertEquals(30.0, portfolio.getBalance(), 0.001);
    }

    @Test
    void shouldRejectNegativeDebit() {
        CreditPortfolio portfolio = new CreditPortfolio();

        assertThrows(InvalidValueException.class,
                () -> portfolio.debit(-10.0));
    }

    @Test
    void shouldAllowNegativeBalanceAfterDebit() {
        CreditPortfolio portfolio = new CreditPortfolio();

        portfolio.recharge(LocalDateTime.now(), 10.0);
        portfolio.debit(20.0);

        assertEquals(-10.0, portfolio.getBalance(), 0.001);
    }

    @Test
    void shouldCheckMinimumBalanceForTravel() {
        CreditPortfolio portfolio = new CreditPortfolio();

        assertFalse(portfolio.hasMinimumBalanceToTravel());

        portfolio.recharge(LocalDateTime.now(), 5.0);

        assertTrue(portfolio.hasMinimumBalanceToTravel());
    }
}

