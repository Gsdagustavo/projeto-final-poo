package com.gsdagustavo.model.statement;

import java.time.LocalDateTime;

/**
 * Something that shows in the user statement, like a recharge or a trip.
 */
public interface StatementEntry {
    /**
     * @return the date and time shown in the statement
     */
    LocalDateTime getStatementDateTime();

    /**
     * @return the value, positive for credit and negative for debit
     */
    double getStatementValue();

    /**
     * @return the description shown in the statement
     */
    String getStatementDescription();
}
