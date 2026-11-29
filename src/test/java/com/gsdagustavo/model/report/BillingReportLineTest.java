package com.gsdagustavo.model.report;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BillingReportLineTest {

    private BillingReportLine line;

    @BeforeEach
    void setUp() {
        line = new BillingReportLine("Bicicleta mecânica");
    }

    @Test
    void shouldStartWithZeroTripsAndAmount() {
        assertEquals(0, line.getTravelCount());
        assertEquals(0.0, line.getTotalAmount(), 0.001);
    }

    @Test
    void shouldAddOneTravel() {
        line.addTravel(2.50);

        assertEquals(1, line.getTravelCount());
        assertEquals(2.50, line.getTotalAmount(), 0.001);
    }

    @Test
    void shouldAccumulateMultipleTravels() {
        line.addTravel(2.50);
        line.addTravel(3.00);
        line.addTravel(1.50);

        assertEquals(3, line.getTravelCount());
        assertEquals(7.00, line.getTotalAmount(), 0.001);
    }

    @Test
    void shouldRoundAccumulatedAmount() {
        line.addTravel(2.345);
        line.addTravel(1.111);

        assertEquals(3.46, line.getTotalAmount(), 0.001);
    }
}
