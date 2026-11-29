package com.gsdagustavo.model.station;

import com.gsdagustavo.model.exception.InvalidValueException;
import com.gsdagustavo.model.exception.NotFoundException;
import com.gsdagustavo.model.exception.StationFullException;
import com.gsdagustavo.model.exception.VehicleAlreadyInUseException;
import com.gsdagustavo.model.vehicle.MechanicalBicycle;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StationTest {

    @Test
    void shouldCreateStation() {
        final var station = new Station("Central", 5);

        assertEquals("Central", station.getName());
        assertEquals(5, station.getTotalVacancies());
        assertEquals(0, station.getOccupiedVacancies());
    }

    @Test
    void shouldRejectNullName() {
        assertThrows(InvalidValueException.class, () -> new Station(null, 5));
    }

    @Test
    void shouldRejectBlankName() {
        assertThrows(InvalidValueException.class, () -> new Station("   ", 5));
    }

    @Test
    void shouldRejectZeroVacancies() {
        assertThrows(InvalidValueException.class, () -> new Station("Central", 0));
    }

    @Test
    void shouldRejectNegativeVacancies() {
        assertThrows(InvalidValueException.class, () -> new Station("Central", -1));
    }

    @Test
    void shouldStoreVehicle() {
        final var station = new Station("Central", 5);
        final var bicycle = new MechanicalBicycle("B001", "Urban");

        station.storeVehicle(bicycle);

        assertEquals(1, station.getOccupiedVacancies());
        assertEquals(4, station.getAvailableVacancies());
        assertTrue(station.getVehicles().contains(bicycle));
    }

    @Test
    void shouldNotStoreDuplicateVehicle() {
        final var station = new Station("Central", 5);
        final var bicycle = new MechanicalBicycle("B001", "Urban");

        station.storeVehicle(bicycle);
        station.storeVehicle(bicycle);

        assertEquals(1, station.getOccupiedVacancies());
    }

    @Test
    void shouldRejectNullVehicle() {
        final var station = new Station("Central", 5);

        assertThrows(InvalidValueException.class, () -> station.storeVehicle(null));
    }

    @Test
    void shouldRejectVehicleWhenStationIsFull() {
        final var station = new Station("Central", 1);

        final var first = new MechanicalBicycle("B001", "Urban");
        final var second = new MechanicalBicycle("B002", "Mountain");

        station.storeVehicle(first);

        assertThrows(StationFullException.class, () -> station.storeVehicle(second));
    }

    @Test
    void shouldRejectVehicleThatIsInUse() {
        final var station = new Station("Central", 5);
        final var bicycle = new MechanicalBicycle("B001", "Urban");

        bicycle.unlock();

        assertThrows(VehicleAlreadyInUseException.class, () -> station.storeVehicle(bicycle));
    }

    @Test
    void shouldFindVehicleByCode() {
        final var station = new Station("Central", 5);
        final var bicycle = new MechanicalBicycle("B001", "Urban");

        station.storeVehicle(bicycle);

        assertEquals(bicycle, station.findVehicle("B001"));
    }

    @Test
    void shouldReturnNullWhenVehicleDoesNotExist() {
        final var station = new Station("Central", 5);

        assertNull(station.findVehicle("B999"));
    }

    @Test
    void shouldReturnNullWhenSearchingWithNullCode() {
        final var station = new Station("Central", 5);

        assertNull(station.findVehicle(null));
    }

    @Test
    void shouldTakeVehicleFromStation() {
        final var station = new Station("Central", 5);
        final var bicycle = new MechanicalBicycle("B001", "Urban");

        station.storeVehicle(bicycle);

        final var takenVehicle = station.takeVehicle("B001");

        assertEquals(bicycle, takenVehicle);
        assertTrue(bicycle.isInUse());
        assertEquals(0, station.getOccupiedVacancies());
    }

    @Test
    void shouldThrowExceptionWhenTakingUnknownVehicle() {
        final var station = new Station("Central", 5);

        assertThrows(NotFoundException.class, () -> station.takeVehicle("B999"));
    }

    @Test
    void shouldIdentifyFullStation() {
        final var station = new Station("Central", 1);
        final var bicycle = new MechanicalBicycle("B001", "Urban");

        assertFalse(station.isFull());

        station.storeVehicle(bicycle);

        assertTrue(station.isFull());
    }

    @Test
    void shouldReturnOnlyAvailableVehicles() {
        final var station = new Station("Central", 5);

        final var available = new MechanicalBicycle("B001", "Urban");
        final var inMaintenance = new MechanicalBicycle("B002", "Mountain");

        station.storeVehicle(available);
        station.storeVehicle(inMaintenance);

        inMaintenance.sendToMaintenance();

        assertEquals(1, station.getAvailableVehicles().size());
        assertTrue(station.getAvailableVehicles().contains(available));
        assertFalse(station.getAvailableVehicles().contains(inMaintenance));
    }
}
