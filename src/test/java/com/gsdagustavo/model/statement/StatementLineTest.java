package com.gsdagustavo.model.statement;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class StatementLineTest {

    @Test
    void shouldIdentifyPositiveValueAsCredit() {
        StatementEntry entry = createEntry(20.0);

        StatementLine line = new StatementLine(entry, 50.0);

        assertTrue(line.isCredit());
    }

    @Test
    void shouldIdentifyNegativeValueAsDebit() {
        StatementEntry entry = createEntry(-10.0);

        StatementLine line = new StatementLine(entry, 40.0);

        assertFalse(line.isCredit());
    }

    @Test
    void shouldIdentifyZeroValueAsCredit() {
        StatementEntry entry = createEntry(0.0);

        StatementLine line = new StatementLine(entry, 50.0);

        assertTrue(line.isCredit());
    }

    private StatementEntry createEntry(double value) {
        return new StatementEntry() {
            @Override
            public LocalDateTime getStatementDateTime() {
                return LocalDateTime.of(2026, 11, 29, 10, 0);
            }

            @Override
            public double getStatementValue() {
                return value;
            }

            @Override
            public String getStatementDescription() {
                return "Test entry";
            }
        };
    }
}
