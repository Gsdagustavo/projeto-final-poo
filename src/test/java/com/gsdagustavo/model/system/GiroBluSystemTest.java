package com.gsdagustavo.model.system;

import com.gsdagustavo.model.exception.DuplicateRegistrationException;
import com.gsdagustavo.model.exception.NotFoundException;
import com.gsdagustavo.model.portfolio.CreditPortfolioRecharge;
import com.gsdagustavo.model.report.BillingReport;
import com.gsdagustavo.model.station.Station;
import com.gsdagustavo.model.subscription.SingleSubscription;
import com.gsdagustavo.model.user.User;
import com.gsdagustavo.model.vehicle.ElectricBicycle;
import com.gsdagustavo.model.vehicle.MechanicalBicycle;
import com.gsdagustavo.model.vehicle.Vehicle;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GiroBluSystemTest {

    private GiroBluSystem system;
    private LocalDateTime startDate;

    @BeforeEach
    void setUp() {
        system = new GiroBluSystem();
        startDate = LocalDateTime.of(2026, 11, 20, 10, 0);
    }

    @Test
    void shouldRegisterStation() {
        Station station = system.registerStation("Central", 10);

        assertNotNull(station);
        assertEquals("Central", station.getName());
        assertSame(station, system.findStation("Central"));
    }

    @Test
    void shouldNotRegisterDuplicateStation() {
        system.registerStation("Central", 10);

        assertThrows(
                DuplicateRegistrationException.class,
                () -> system.registerStation("central", 5)
        );
    }

    @Test
    void shouldRegisterVehicleAtStation() {
        system.registerStation("Central", 10);
        Vehicle vehicle = new MechanicalBicycle("B001", "Urban");

        system.registerVehicle(vehicle, "Central");

        assertSame(vehicle, system.findVehicle("B001"));
        assertTrue(system.getAvailableVehicles("Central").contains(vehicle));
    }

    @Test
    void shouldNotRegisterNullVehicle() {
        system.registerStation("Central", 10);

        assertThrows(
                RuntimeException.class,
                () -> system.registerVehicle(null, "Central")
        );
    }

    @Test
    void shouldNotRegisterDuplicateVehicle() {
        system.registerStation("Central", 10);
        system.registerVehicle(
                new MechanicalBicycle("B001", "Urban"),
                "Central"
        );

        assertThrows(
                DuplicateRegistrationException.class,
                () -> system.registerVehicle(
                        new MechanicalBicycle("B001", "Mountain"),
                        "Central"
                )
        );
    }

    @Test
    void shouldNotRegisterVehicleAtUnknownStation() {
        Vehicle vehicle = new MechanicalBicycle("B001", "Urban");

        assertThrows(
                NotFoundException.class,
                () -> system.registerVehicle(vehicle, "Unknown")
        );
    }

    @Test
    void shouldRegisterUser() {
        User user = system.registerUser(
                "John",
                "john@example.com",
                new SingleSubscription()
        );

        assertNotNull(user);
        assertSame(user, system.findUser("john@example.com"));
    }

    @Test
    void shouldNotRegisterDuplicateUser() {
        system.registerUser(
                "John",
                "john@example.com",
                new SingleSubscription()
        );

        assertThrows(
                DuplicateRegistrationException.class,
                () -> system.registerUser(
                        "Another John",
                        "JOHN@example.com",
                        new SingleSubscription()
                )
        );
    }

    @Test
    void shouldFindStationIgnoringCaseAndSpaces() {
        Station station = system.registerStation("Central", 10);

        assertSame(station, system.findStation(" central "));
    }

    @Test
    void shouldThrowWhenStationIsNotFound() {
        assertThrows(
                NotFoundException.class,
                () -> system.findStation("Unknown")
        );
    }

    @Test
    void shouldFindUserIgnoringCaseAndSpaces() {
        User user = system.registerUser(
                "John",
                "john@example.com",
                new SingleSubscription()
        );

        assertSame(user, system.findUser(" JOHN@example.com "));
    }

    @Test
    void shouldThrowWhenUserIsNotFound() {
        assertThrows(
                NotFoundException.class,
                () -> system.findUser("unknown@example.com")
        );
    }

    @Test
    void shouldFindVehicle() {
        system.registerStation("Central", 10);
        Vehicle vehicle = new MechanicalBicycle("B001", "Urban");
        system.registerVehicle(vehicle, "Central");

        assertSame(vehicle, system.findVehicle("B001"));
    }

    @Test
    void shouldThrowWhenVehicleIsNotFound() {
        assertThrows(
                NotFoundException.class,
                () -> system.findVehicle("UNKNOWN")
        );
    }

    @Test
    void shouldRechargeUserCredits() {
        system.registerUser(
                "John",
                "john@example.com",
                new SingleSubscription()
        );

        CreditPortfolioRecharge recharge = system.rechargeUserCredits(
                "john@example.com",
                startDate,
                20.0
        );

        assertNotNull(recharge);
        assertEquals(
                20.0,
                system.findUser("john@example.com")
                        .getCreditPortfolio()
                        .getBalance()
        );
    }

    @Test
    void shouldStartTravel() {
        system.registerStation("Central", 10);
        system.registerUser(
                "John",
                "john@example.com",
                new SingleSubscription()
        );

        system.registerVehicle(
                new MechanicalBicycle("B001", "Urban"),
                "Central"
        );

        system.rechargeUserCredits(
                "john@example.com",
                startDate.minusMinutes(1),
                20.0
        );

        var travel = system.startTravel(
                "john@example.com",
                "B001",
                "Central",
                startDate
        );

        assertNotNull(travel);
        assertTrue(system.findUser("john@example.com").hasTravelInProgress());
        assertTrue(system.findVehicle("B001").isInUse());
    }

    @Test
    void shouldFinishTravel() {
        system.registerStation("Central", 10);
        system.registerStation("Destination", 10);

        system.registerUser(
                "John",
                "john@example.com",
                new SingleSubscription()
        );

        system.registerVehicle(
                new MechanicalBicycle("B001", "Urban"),
                "Central"
        );

        system.rechargeUserCredits(
                "john@example.com",
                startDate.minusMinutes(1),
                20.0
        );

        system.startTravel(
                "john@example.com",
                "B001",
                "Central",
                startDate
        );

        var travel = system.finishTravel(
                "john@example.com",
                "Destination",
                startDate.plusMinutes(10)
        );

        assertTrue(travel.isFinished());
        assertFalse(system.findUser("john@example.com").hasTravelInProgress());
        assertSame(
                travel.getVehicle(),
                system.findVehicle("B001")
        );
        assertTrue(
                system.getAvailableVehicles("Destination")
                        .contains(travel.getVehicle())
        );
    }

    @Test
    void shouldSendVehicleToMaintenance() {
        system.registerStation("Central", 10);
        system.registerVehicle(
                new MechanicalBicycle("B001", "Urban"),
                "Central"
        );

        system.sendVehicleToMaintenance("B001");

        assertTrue(system.findVehicle("B001").isInMaintenance());
    }

    @Test
    void shouldReturnVehicleFromMaintenance() {
        system.registerStation("Central", 10);
        system.registerVehicle(
                new MechanicalBicycle("B001", "Urban"),
                "Central"
        );

        system.sendVehicleToMaintenance("B001");
        system.returnVehicleFromMaintenance("B001");

        assertTrue(system.findVehicle("B001").isAvailable());
    }

    @Test
    void shouldRechargeVehicleBattery() {
        system.registerStation("Central", 10);
        ElectricBicycle vehicle =
                new ElectricBicycle("EB001", "Electric", 50);

        system.registerVehicle(vehicle, "Central");
        system.rechargeVehicleBattery("EB001");

        assertEquals(100, vehicle.getBatteryPercentage());
    }

    @Test
    void shouldGetAvailableVehiclesAtStation() {
        system.registerStation("Central", 10);

        Vehicle available = new MechanicalBicycle("B001", "Urban");
        Vehicle inMaintenance = new MechanicalBicycle("B002", "Mountain");

        system.registerVehicle(available, "Central");
        system.registerVehicle(inMaintenance, "Central");
        system.sendVehicleToMaintenance("B002");

        List<Vehicle> vehicles =
                system.getAvailableVehicles("Central");

        assertEquals(1, vehicles.size());
        assertTrue(vehicles.contains(available));
        assertFalse(vehicles.contains(inMaintenance));
    }

    @Test
    void shouldGetUserStatement() {
        system.registerUser(
                "John",
                "john@example.com",
                new SingleSubscription()
        );

        system.rechargeUserCredits(
                "john@example.com",
                startDate,
                20.0
        );

        assertEquals(
                1,
                system.getStatement("john@example.com").size()
        );
    }

    @Test
    void shouldGenerateEmptyBillingReport() {
        LocalDate date = startDate.toLocalDate();

        BillingReport report = system.getBillingReport(date, date);

        assertNotNull(report);
        assertEquals(0, report.getTotalTravelCount());
        assertEquals(0.0, report.getTotalAmount());
        assertTrue(report.getLines().isEmpty());
    }

    @Test
    void shouldIncludeFinishedTravelInBillingReport() {
        system.registerStation("Central", 10);
        system.registerStation("Destination", 10);

        system.registerUser(
                "John",
                "john@example.com",
                new SingleSubscription()
        );

        system.registerVehicle(
                new MechanicalBicycle("B001", "Urban"),
                "Central"
        );

        system.rechargeUserCredits(
                "john@example.com",
                startDate.minusMinutes(1),
                20.0
        );

        system.startTravel(
                "john@example.com",
                "B001",
                "Central",
                startDate
        );

        system.finishTravel(
                "john@example.com",
                "Destination",
                startDate.plusMinutes(10)
        );

        BillingReport report = system.getBillingReport(
                startDate.toLocalDate(),
                startDate.toLocalDate()
        );

        assertEquals(1, report.getTotalTravelCount());
        assertEquals(2.5, report.getTotalAmount());
        assertEquals(1, report.getLines().size());
    }

    @Test
    void shouldExcludeTravelOutsideBillingPeriod() {
        system.registerStation("Central", 10);
        system.registerStation("Destination", 10);

        system.registerUser(
                "John",
                "john@example.com",
                new SingleSubscription()
        );

        system.registerVehicle(
                new MechanicalBicycle("B001", "Urban"),
                "Central"
        );

        system.rechargeUserCredits(
                "john@example.com",
                startDate.minusMinutes(1),
                20.0
        );

        system.startTravel(
                "john@example.com",
                "B001",
                "Central",
                startDate
        );

        system.finishTravel(
                "john@example.com",
                "Destination",
                startDate.plusMinutes(10)
        );

        BillingReport report = system.getBillingReport(
                startDate.toLocalDate().plusDays(1),
                startDate.toLocalDate().plusDays(2)
        );

        assertEquals(0, report.getTotalTravelCount());
        assertEquals(0.0, report.getTotalAmount());
    }
}
