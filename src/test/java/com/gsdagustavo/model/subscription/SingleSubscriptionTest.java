package com.gsdagustavo.model.subscription;

import com.gsdagustavo.model.exception.InvalidValueException;
import com.gsdagustavo.model.vehicle.ElectricBicycle;
import com.gsdagustavo.model.vehicle.MechanicalBicycle;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SingleSubscriptionTest {

    private final SingleSubscription subscription = new SingleSubscription();

    @Test
    void shouldCalculateFullPriceForMechanicalBicycle() {
        MechanicalBicycle bicycle = new MechanicalBicycle("B001", "Urban");

        assertEquals(2.50, subscription.calculatePriceToPay(bicycle, 10), 0.001);
    }

    @Test
    void shouldCalculateFullPriceForElectricBicycle() {
        ElectricBicycle bicycle = new ElectricBicycle("E001", "Urban", 80);

        assertEquals(3.50, subscription.calculatePriceToPay(bicycle, 5), 0.001);
    }

    @Test
    void shouldChargeUnlockingFeeForZeroMinutes() {
        MechanicalBicycle bicycle = new MechanicalBicycle("B001", "Urban");

        assertEquals(1.00, subscription.calculatePriceToPay(bicycle, 0), 0.001);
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
