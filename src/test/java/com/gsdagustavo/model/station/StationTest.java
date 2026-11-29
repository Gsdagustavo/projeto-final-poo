package com.gsdagustavo.model.station;

import com.gsdagustavo.model.exception.InvalidValueException;
import com.gsdagustavo.model.exception.NotFoundException;
import com.gsdagustavo.model.exception.StationFullException;
import com.gsdagustavo.model.exception.VehicleAlreadyInUseException;
import com.gsdagustavo.model.vehicle.MechanicalBicycle;
import com.gsdagustavo.model.vehicle.Vehicle;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StationTest {

    @Test
    void shouldCreateStation() {
        Station station = new Station("Central", 5);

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
        Station station = new Station("Central", 5);
        Vehicle bicycle = new MechanicalBicycle("B001", "Urban");

        station.storeVehicle(bicycle);

        assertEquals(1, station.getOccupiedVacancies());
        assertEquals(4, station.getAvailableVacancies());
        assertTrue(station.getVehicles().contains(bicycle));
    }

    @Test
    void shouldNotStoreDuplicateVehicle() {
        Station station = new Station("Central", 5);
        Vehicle bicycle = new MechanicalBicycle("B001", "Urban");

        station.storeVehicle(bicycle);
        station.storeVehicle(bicycle);

        assertEquals(1, station.getOccupiedVacancies());
    }

    @Test
    void shouldRejectNullVehicle() {
        Station station = new Station("Central", 5);

        assertThrows(InvalidValueException.class, () -> station.storeVehicle(null));
    }

    @Test
    void shouldRejectVehicleWhenStationIsFull() {
        Station station = new Station("Central", 1);

        Vehicle first = new MechanicalBicycle("B001", "Urban");
        Vehicle second = new MechanicalBicycle("B002", "Mountain");

        station.storeVehicle(first);

        assertThrows(StationFullException.class, () -> station.storeVehicle(second));
    }

    @Test
    void shouldRejectVehicleThatIsInUse() {
        Station station = new Station("Central", 5);
        Vehicle bicycle = new MechanicalBicycle("B001", "Urban");

        bicycle.unlock();

        assertThrows(VehicleAlreadyInUseException.class, () -> station.storeVehicle(bicycle));
    }

    @Test
    void shouldFindVehicleByCode() {
        Station station = new Station("Central", 5);
        Vehicle bicycle = new MechanicalBicycle("B001", "Urban");

        station.storeVehicle(bicycle);

        assertEquals(bicycle, station.findVehicle("B001"));
    }

    @Test
    void shouldReturnNullWhenVehicleDoesNotExist() {
        Station station = new Station("Central", 5);

        assertNull(station.findVehicle("B999"));
    }

    @Test
    void shouldReturnNullWhenSearchingWithNullCode() {
        Station station = new Station("Central", 5);

        assertNull(station.findVehicle(null));
    }

    @Test
    void shouldTakeVehicleFromStation() {
        Station station = new Station("Central", 5);
        Vehicle bicycle = new MechanicalBicycle("B001", "Urban");

        station.storeVehicle(bicycle);

        Vehicle takenVehicle = station.takeVehicle("B001");

        assertEquals(bicycle, takenVehicle);
        assertTrue(bicycle.isInUse());
        assertEquals(0, station.getOccupiedVacancies());
    }

    @Test
    void shouldThrowExceptionWhenTakingUnknownVehicle() {
        Station station = new Station("Central", 5);

        assertThrows(NotFoundException.class, () -> station.takeVehicle("B999"));
    }

    @Test
    void shouldIdentifyFullStation() {
        Station station = new Station("Central", 1);
        Vehicle bicycle = new MechanicalBicycle("B001", "Urban");

        assertFalse(station.isFull());

        station.storeVehicle(bicycle);

        assertTrue(station.isFull());
    }

    @Test
    void shouldReturnOnlyAvailableVehicles() {
        Station station = new Station("Central", 5);

        Vehicle available = new MechanicalBicycle("B001", "Urban");
        Vehicle inMaintenance = new MechanicalBicycle("B002", "Mountain");

        station.storeVehicle(available);
        station.storeVehicle(inMaintenance);

        inMaintenance.sendToMaintenance();

        assertEquals(1, station.getAvailableVehicles().size());
        assertTrue(station.getAvailableVehicles().contains(available));
        assertFalse(station.getAvailableVehicles().contains(inMaintenance));
    }
}
