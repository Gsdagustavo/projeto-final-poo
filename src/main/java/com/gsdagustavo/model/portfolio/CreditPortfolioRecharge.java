package com.gsdagustavo.model.portfolio;

import com.gsdagustavo.model.exception.InvalidDateException;
import com.gsdagustavo.model.exception.InvalidValueException;
import com.gsdagustavo.model.statement.StatementEntry;
import com.gsdagustavo.model.util.MoneyUtils;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * A recharge of the wallet. Shows in the statement as a credit.
 */
public class CreditPortfolioRecharge implements StatementEntry, Serializable {
    private final LocalDateTime rechargedAt;
    private final double value;

    /**
     * Creates a recharge. The value is rounded to two decimals.
     *
     * @param rechargedAt the date and time of the recharge
     * @param value       the amount
     * @throws InvalidDateException  if the date is null
     * @throws InvalidValueException if the value is not positive
     */
    public CreditPortfolioRecharge(LocalDateTime rechargedAt, double value) {
        if (rechargedAt == null) {
            throw new InvalidDateException("A data e hora da recarga são obrigatórias.");
        }
        final var roundedValue = MoneyUtils.round(value);
        if (roundedValue <= 0) {
            throw new InvalidValueException("O valor da recarga deve ser positivo.");
        }
        this.rechargedAt = rechargedAt;
        this.value = roundedValue;
    }

    /**
     * @return the date and time of the recharge
     */
    public LocalDateTime getRechargedAt() {
        return rechargedAt;
    }

    /**
     * @return the amount
     */
    public double getValue() {
        return value;
    }

    @Override
    public LocalDateTime getStatementDateTime() {
        return rechargedAt;
    }

    @Override
    public double getStatementValue() {
        return value;
    }

    @Override
    public String getStatementDescription() {
        return "Recarga";
    }
}
