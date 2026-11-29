
package com.gsdagustavo.model.vehicle;

import com.gsdagustavo.model.exception.InvalidValueException;
import com.gsdagustavo.model.exception.VehicleAlreadyInUseException;
import com.gsdagustavo.model.exception.VehicleHasNoBatteryException;
import com.gsdagustavo.model.exception.VehicleInMaintenanceException;
import com.gsdagustavo.model.exception.VehicleNotInMaintenanceException;
import com.gsdagustavo.model.exception.VehicleNotInUseException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VehicleTest {

    private Vehicle vehicle;

    @BeforeEach
    void setUp() {
        vehicle = new MechanicalBicycle("B001", "Urban");
    }

    @Test
    void shouldRejectNullCode() {
        assertThrows(
                InvalidValueException.class,
                () -> new MechanicalBicycle(null, "Urban")
        );
    }

    @Test
    void shouldRejectBlankCode() {
        assertThrows(
                InvalidValueException.class,
                () -> new MechanicalBicycle("   ", "Urban")
        );
    }

    @Test
    void shouldRejectNullModel() {
        assertThrows(
                InvalidValueException.class,
                () -> new MechanicalBicycle("B001", null)
        );
    }

    @Test
    void shouldRejectBlankModel() {
        assertThrows(
                InvalidValueException.class,
                () -> new MechanicalBicycle("B001", "   ")
        );
    }

    @Test
    void shouldUnlockAvailableVehicle() {
        vehicle.unlock();

        assertTrue(vehicle.isInUse());
        assertFalse(vehicle.isAvailable());
    }

    @Test
    void shouldRejectUnlockWhenAlreadyInUse() {
        vehicle.unlock();

        assertThrows(
                VehicleAlreadyInUseException.class,
                vehicle::unlock
        );
    }

    @Test
    void shouldRejectUnlockWhenInMaintenance() {
        vehicle.sendToMaintenance();

        assertThrows(
                VehicleInMaintenanceException.class,
                vehicle::unlock
        );
    }

    @Test
    void shouldCalculateFullPrice() {
        assertEquals(2.50, vehicle.calculateFullPrice(10), 0.001);
    }

    @Test
    void shouldRejectNegativeTravelDuration() {
        assertThrows(
                InvalidValueException.class,
                () -> vehicle.calculateFullPrice(-1)
        );
    }

    @Test
    void shouldFinishVehicleUse() {
        vehicle.unlock();
        vehicle.finishUse(10);

        assertTrue(vehicle.isAvailable());
        assertFalse(vehicle.isInUse());
    }

    @Test
    void shouldRejectFinishingVehicleThatIsNotInUse() {
        assertThrows(
                VehicleNotInUseException.class,
                () -> vehicle.finishUse(10)
        );
    }

    @Test
    void shouldRejectNegativeDurationWhenFinishingUse() {
        vehicle.unlock();

        assertThrows(
                InvalidValueException.class,
                () -> vehicle.finishUse(-1)
        );
    }

    @Test
    void shouldRejectBatteryRechargeForMechanicalBicycle() {
        assertThrows(
                VehicleHasNoBatteryException.class,
                vehicle::rechargeBattery
        );
    }

    @Test
    void shouldSendVehicleToMaintenance() {
        vehicle.sendToMaintenance();

        assertTrue(vehicle.isInMaintenance());
    }

    @Test
    void shouldRejectSendingVehicleInUseToMaintenance() {
        vehicle.unlock();

        assertThrows(
                VehicleAlreadyInUseException.class,
                vehicle::sendToMaintenance
        );
    }

    @Test
    void shouldRejectSendingVehicleAlreadyInMaintenance() {
        vehicle.sendToMaintenance();

        assertThrows(
                VehicleInMaintenanceException.class,
                vehicle::sendToMaintenance
        );
    }

    @Test
    void shouldReturnVehicleFromMaintenance() {
        vehicle.sendToMaintenance();
        vehicle.returnFromMaintenance();

        assertTrue(vehicle.isAvailable());
    }

    @Test
    void shouldRejectReturningVehicleNotInMaintenance() {
        assertThrows(
                VehicleNotInMaintenanceException.class,
                vehicle::returnFromMaintenance
        );
    }

    @Test
    void shouldAcceptStudentDiscount() {
        assertTrue(vehicle.acceptsStudentDiscount());
    }

    @Test
    void shouldGenerateVehicleDescription() {
        assertEquals(
                "Bicicleta mecânica | código: B001 | modelo: Urban",
                vehicle.getDescription()
        );
    }
}
