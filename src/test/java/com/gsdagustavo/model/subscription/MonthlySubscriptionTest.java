package com.gsdagustavo.model.subscription;

import com.gsdagustavo.model.exception.InvalidValueException;
import com.gsdagustavo.model.vehicle.ElectricScooter;
import com.gsdagustavo.model.vehicle.MechanicalBicycle;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MonthlySubscriptionTest {

    private final MonthlySubscription subscription = new MonthlySubscription();

    @Test
    void shouldProvideFifteenFreeMinutes() {
        MechanicalBicycle bicycle = new MechanicalBicycle("B001", "Urban");

        assertEquals(0.0, subscription.calculatePriceToPay(bicycle, 15), 0.001);
    }

    @Test
    void shouldNotChargeForLessThanFifteenMinutes() {
        MechanicalBicycle bicycle = new MechanicalBicycle("B001", "Urban");

        assertEquals(0.0, subscription.calculatePriceToPay(bicycle, 10), 0.001);
    }

    @Test
    void shouldChargeOnlyMinutesExceedingFreeLimit() {
        MechanicalBicycle bicycle = new MechanicalBicycle("B001", "Urban");

        assertEquals(0.75, subscription.calculatePriceToPay(bicycle, 20), 0.001);
    }

    @Test
    void shouldCalculatePriceUsingElectricScooterRate() {
        ElectricScooter scooter = new ElectricScooter("S001", "Urban", 80);

        assertEquals(2.00, subscription.calculatePriceToPay(scooter, 20), 0.001);
    }

    @Test
    void shouldNotCalculatePriceWithNullVehicle() {
        assertThrows(
                InvalidValueException.class,
                () -> subscription.calculatePriceToPay(null, 10)
        );
    }

    @Test
    void shouldNotCalculatePriceWithNegativeMinutes() {
        MechanicalBicycle bicycle = new MechanicalBicycle("B001", "Urban");

        assertThrows(
                InvalidValueException.class,
                () -> subscription.calculatePriceToPay(bicycle, -1)
        );
    }
}
