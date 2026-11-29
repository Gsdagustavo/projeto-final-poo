package com.gsdagustavo.model.subscription;

import com.gsdagustavo.model.exception.InvalidValueException;
import com.gsdagustavo.model.vehicle.ElectricBicycle;
import com.gsdagustavo.model.vehicle.ElectricScooter;
import com.gsdagustavo.model.vehicle.MechanicalBicycle;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentSubscriptionTest {

    private final StudentSubscription subscription = new StudentSubscription();

    @Test
    void shouldApplyFiftyPercentDiscountToMechanicalBicycle() {
        MechanicalBicycle bicycle = new MechanicalBicycle("B001", "Urban");

        assertEquals(1.25, subscription.calculatePriceToPay(bicycle, 10), 0.001);
    }

    @Test
    void shouldApplyFiftyPercentDiscountToElectricBicycle() {
        ElectricBicycle bicycle = new ElectricBicycle("E001", "Urban", 80);

        assertEquals(1.75, subscription.calculatePriceToPay(bicycle, 5), 0.001);
    }

    @Test
    void shouldNotApplyDiscountToElectricScooter() {
        ElectricScooter scooter = new ElectricScooter("S001", "Urban", 80);

        assertEquals(5.00, subscription.calculatePriceToPay(scooter, 5), 0.001);
    }

    @Test
    void shouldApplyDiscountToUnlockingFee() {
        MechanicalBicycle bicycle = new MechanicalBicycle("B001", "Urban");

        assertEquals(0.50, subscription.calculatePriceToPay(bicycle, 0), 0.001);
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
