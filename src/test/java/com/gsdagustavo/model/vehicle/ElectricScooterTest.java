package com.gsdagustavo.model.vehicle;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ElectricScooterTest {

    private ElectricScooter scooter;

    @BeforeEach
    void setUp() {
        scooter = new ElectricScooter("S001", "City", 80);
    }

    @Test
    void shouldNotAcceptStudentDiscount() {
        assertFalse(scooter.acceptsStudentDiscount());
    }

    @Test
    void shouldCalculateFullPrice() {
        assertEquals(7.0, scooter.calculateFullPrice(10), 0.001);
    }

    @Test
    void shouldConsumeTwoPercentBatteryPerMinute() {
        scooter.unlock();
        scooter.finishUse(10);

        assertEquals(60, scooter.getBatteryPercentage());
    }
}
