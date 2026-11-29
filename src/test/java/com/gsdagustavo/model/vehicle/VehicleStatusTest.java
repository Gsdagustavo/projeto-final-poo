package com.gsdagustavo.model.vehicle;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VehicleStatusTest {

    @Test
    void shouldContainAllVehicleStatuses() {
        assertEquals(3, VehicleStatus.values().length);
    }

    @Test
    void shouldContainAvailableStatus() {
        assertNotNull(VehicleStatus.valueOf("AVAILABLE"));
    }

    @Test
    void shouldContainInUseStatus() {
        assertNotNull(VehicleStatus.valueOf("IN_USE"));
    }

    @Test
    void shouldContainInMaintenanceStatus() {
        assertNotNull(VehicleStatus.valueOf("IN_MAINTENANCE"));
    }
}
