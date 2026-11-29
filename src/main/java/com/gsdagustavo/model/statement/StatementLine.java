package com.gsdagustavo.model.statement;

import java.time.LocalDateTime;

/**
 * A line of the user statement: an entry and the balance after it.
 */
public class StatementLine {
    private final StatementEntry entry;
    private final double balanceAfter;

    /**
     * @param entry        the recharge or trip
     * @param balanceAfter the balance after this entry
     */
    public StatementLine(StatementEntry entry, double balanceAfter) {
        this.entry = entry;
        this.balanceAfter = balanceAfter;
    }

    /**
     * @return the date and time of the entry
     */
    public LocalDateTime getDateTime() {
        return entry.getStatementDateTime();
    }

    /**
     * @return the entry description
     */
    public String getDescription() {
        return entry.getStatementDescription();
    }

    /**
     * @return the entry value, positive for credit and negative for debit
     */
    public double getValue() {
        return entry.getStatementValue();
    }

    /**
     * @return true if the entry is a credit
     */
    public boolean isCredit() {
        return entry.getStatementValue() >= 0;
    }

    /**
     * @return the balance after this entry
     */
    public double getBalanceAfter() {
        return balanceAfter;
    }
}
