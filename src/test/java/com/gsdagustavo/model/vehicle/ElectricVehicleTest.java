package com.gsdagustavo.model.vehicle;

import com.gsdagustavo.model.exception.ElectricVehicleChargeTooLowException;
import com.gsdagustavo.model.exception.InvalidValueException;
import com.gsdagustavo.model.exception.VehicleNotAvailableForRechargingException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ElectricVehicleTest {

    @Test
    void shouldCreateElectricVehicle() {
        final var vehicle = new ElectricBicycle("E001", "Urban", 80);

        assertEquals(80, vehicle.getBatteryPercentage());
    }

    @Test
    void shouldRejectBatteryBelowZero() {
        assertThrows(InvalidValueException.class,
                () -> new ElectricBicycle("E001", "Urban", -1));
    }

    @Test
    void shouldRejectBatteryAboveOneHundred() {
        assertThrows(InvalidValueException.class,
                () -> new ElectricBicycle("E001", "Urban", 101));
    }

    @Test
    void shouldAcceptZeroBattery() {
        final var vehicle = new ElectricBicycle("E001", "Urban", 0);

        assertEquals(0, vehicle.getBatteryPercentage());
    }

    @Test
    void shouldAcceptFullBattery() {
        final var vehicle = new ElectricBicycle("E001", "Urban", 100);

        assertEquals(100, vehicle.getBatteryPercentage());
    }

    @Test
    void shouldUnlockWithMinimumBattery() {
        final var vehicle = new ElectricBicycle("E001", "Urban", 20);

        vehicle.unlock();

        assertTrue(vehicle.isInUse());
    }

    @Test
    void shouldRejectUnlockWithInsufficientBattery() {
        final var vehicle = new ElectricBicycle("E001", "Urban", 19);

        assertThrows(ElectricVehicleChargeTooLowException.class,
                vehicle::unlock);
    }

    @Test
    void shouldConsumeBatteryAfterUse() {
        final var vehicle = new ElectricBicycle("E001", "Urban", 80);

        vehicle.unlock();
        vehicle.finishUse(30);

        assertEquals(50, vehicle.getBatteryPercentage());
    }

    @Test
    void shouldNotAllowBatteryBelowZero() {
        assertThrows(
                InvalidValueException.class,
                () -> new ElectricBicycle("EB001", "Electric Bike", -1)
        );
    }

    @Test
    void shouldRechargeBatteryToOneHundred() {
        final var vehicle = new ElectricBicycle("E001", "Urban", 40);

        vehicle.rechargeBattery();

        assertEquals(100, vehicle.getBatteryPercentage());
    }

    @Test
    void shouldRejectRechargeWhileInUse() {
        final var vehicle = new ElectricBicycle("E001", "Urban", 80);

        vehicle.unlock();

        assertThrows(VehicleNotAvailableForRechargingException.class,
                vehicle::rechargeBattery);
    }

    @Test
    void shouldIncludeBatteryInDescription() {
        final var vehicle = new ElectricBicycle("E001", "Urban", 75);

        assertTrue(vehicle.getDescription().contains("bateria: 75%"));
    }
}
