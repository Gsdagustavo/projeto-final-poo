package com.gsdagustavo.model.vehicle;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MechanicalBicycleTest {

    private MechanicalBicycle bicycle;

    @BeforeEach
    void setUp() {
        bicycle = new MechanicalBicycle("M001", "Classic");
    }

    @Test
    void shouldCalculateFullPrice() {
        assertEquals(2.50, bicycle.calculateFullPrice(10), 0.001);
    }

    @Test
    void shouldAcceptStudentDiscount() {
        assertTrue(bicycle.acceptsStudentDiscount());
    }

    @Test
    void shouldBecomeAvailableAfterUse() {
        bicycle.unlock();
        bicycle.finishUse(30);

        assertTrue(bicycle.isAvailable());
    }
}
