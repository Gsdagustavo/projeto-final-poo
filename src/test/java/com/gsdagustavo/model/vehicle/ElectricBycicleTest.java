package com.gsdagustavo.model.vehicle;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ElectricBicycleTest {

    private ElectricBicycle bicycle;

    @BeforeEach
    void setUp() {
        bicycle = new ElectricBicycle("E001", "Urban", 80);
    }

    @Test
    void shouldReturnCorrectTypeName() {
        assertEquals("Bicicleta elétrica", bicycle.getTypeName());
    }

    @Test
    void shouldReturnCorrectUnlockingFee() {
        assertEquals(2.0, bicycle.getUnlockingFee(), 0.001);
    }

    @Test
    void shouldReturnCorrectCostPerMinute() {
        assertEquals(0.30, bicycle.getCostPerMinuteUsed(), 0.001);
    }

    @Test
    void shouldReturnCorrectBatteryConsumption() {
        assertEquals(1, bicycle.getBatteryUsagePercentagePerMinute());
    }

    @Test
    void shouldAcceptStudentDiscount() {
        assertTrue(bicycle.acceptsStudentDiscount());
    }

    @Test
    void shouldCalculateFullPrice() {
        assertEquals(5.0, bicycle.calculateFullPrice(10), 0.001);
    }
}
