package com.gsdagustavo.model.portfolio;

import com.gsdagustavo.model.exception.InvalidValueException;
import com.gsdagustavo.model.util.MoneyUtils;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * A prepaid credit wallet. The balance starts at zero and can go negative after a debit.
 */
public class CreditPortfolio implements Serializable {
    /** Minimum balance needed to start a trip. */
    public static final double MINIMUM_BALANCE_TO_TRAVEL = 5.0;
    private final List<CreditPortfolioRecharge> recharges;
    private double balance;

    /**
     * Creates an empty wallet.
     */
    public CreditPortfolio() {
        this.balance = 0;
        this.recharges = new ArrayList<>();
    }

    /**
     * @return the current balance
     */
    public double getBalance() {
        return balance;
    }

    /**
     * @return all recharges
     */
    public List<CreditPortfolioRecharge> getRecharges() {
        return recharges;
    }

    /**
     * Adds a recharge and increases the balance.
     *
     * @param rechargedAt the date and time of the recharge
     * @param value       the amount, must be positive
     * @return the recharge
     */
    public CreditPortfolioRecharge recharge(LocalDateTime rechargedAt, double value) {
        CreditPortfolioRecharge recharge = new CreditPortfolioRecharge(rechargedAt, value);
        recharges.add(recharge);
        this.balance = MoneyUtils.round(balance + recharge.getValue());
        return recharge;
    }

    /**
     * Takes a value from the balance. The balance can go negative.
     *
     * @param value the amount to take
     * @throws InvalidValueException if the value is negative
     */
    public void debit(double value) {
        if (value < 0) {
            throw new InvalidValueException("O valor do débito não pode ser negativo.");
        }
        this.balance = MoneyUtils.round(balance - value);
    }

    /**
     * @return true if the balance is enough to start a trip
     */
    public boolean hasMinimumBalanceToTravel() {
        return balance >= MINIMUM_BALANCE_TO_TRAVEL;
    }
}
