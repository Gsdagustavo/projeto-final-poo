package com.gsdagustavo.model.travel;

import com.gsdagustavo.model.exception.InvalidDateException;
import com.gsdagustavo.model.exception.InvalidValueException;
import com.gsdagustavo.model.exception.NoTravelInProgressException;
import com.gsdagustavo.model.exception.StationFullException;
import com.gsdagustavo.model.station.Station;
import com.gsdagustavo.model.subscription.SingleSubscription;
import com.gsdagustavo.model.vehicle.MechanicalBicycle;
import com.gsdagustavo.model.vehicle.Vehicle;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class TravelTest {

    private Station origin;
    private Station destination;
    private Vehicle vehicle;
    private LocalDateTime startDate;
    private Travel travel;

    @BeforeEach
    void setUp() {
        origin = new Station("Central", 5);
        destination = new Station("University", 5);

        vehicle = new MechanicalBicycle("B001", "Urban");

        startDate = LocalDateTime.of(2026, 11, 29, 10, 0);

        origin.storeVehicle(vehicle);
        origin.takeVehicle("B001");

        travel = new Travel(vehicle, origin, startDate);
    }

    @Test
    void shouldCreateTravelAsUnfinished() {
        assertFalse(travel.isFinished());
    }

    @Test
    void shouldNotCreateTravelWithNullVehicle() {
        assertThrows(
                InvalidValueException.class,
                () -> new Travel(null, origin, startDate)
        );
    }

    @Test
    void shouldNotCreateTravelWithNullOriginStation() {
        assertThrows(
                InvalidValueException.class,
                () -> new Travel(vehicle, null, startDate)
        );
    }

    @Test
    void shouldNotCreateTravelWithNullStartDate() {
        assertThrows(
                InvalidDateException.class,
                () -> new Travel(vehicle, origin, null)
        );
    }

    @Test
    void shouldFinishTravelSuccessfully() {
        LocalDateTime endDate = startDate.plusMinutes(10);

        travel.finish(
                destination,
                endDate,
                new SingleSubscription()
        );

        assertTrue(travel.isFinished());
        assertEquals(10, travel.getDurationInMinutes());
        assertEquals(2.50, travel.getPrice(), 0.001);
        assertTrue(destination.getVehicles().contains(vehicle));
        assertTrue(vehicle.isAvailable());
    }

    @Test
    void shouldNotFinishTravelWithNullDestination() {
        assertThrows(
                InvalidValueException.class,
                () -> travel.finish(
                        null,
                        startDate.plusMinutes(10),
                        new SingleSubscription()
                )
        );

        assertFalse(travel.isFinished());
    }

    @Test
    void shouldNotFinishTravelWithNullSubscription() {
        assertThrows(
                InvalidValueException.class,
                () -> travel.finish(
                        destination,
                        startDate.plusMinutes(10),
                        null
                )
        );

        assertFalse(travel.isFinished());
    }

    @Test
    void shouldNotFinishTravelWithNullEndDate() {
        assertThrows(
                InvalidDateException.class,
                () -> travel.finish(
                        destination,
                        null,
                        new SingleSubscription()
                )
        );

        assertFalse(travel.isFinished());
    }

    @Test
    void shouldNotFinishTravelWithEndDateBeforeStartDate() {
        assertThrows(
                InvalidDateException.class,
                () -> travel.finish(
                        destination,
                        startDate.minusMinutes(1),
                        new SingleSubscription()
                )
        );

        assertFalse(travel.isFinished());
    }

    @Test
    void shouldNotFinishTravelWithEndDateEqualToStartDate() {
        assertThrows(
                InvalidDateException.class,
                () -> travel.finish(
                        destination,
                        startDate,
                        new SingleSubscription()
                )
        );

        assertFalse(travel.isFinished());
    }

    @Test
    void shouldNotFinishTravelAtFullStation() {
        destination.storeVehicle(new MechanicalBicycle("B002", "Mountain"));

        destination.storeVehicle(new MechanicalBicycle("B003", "Road"));

        destination.storeVehicle(new MechanicalBicycle("B004", "Urban"));

        destination.storeVehicle(new MechanicalBicycle("B005", "City"));

        destination.storeVehicle(new MechanicalBicycle("B006", "Classic"));

        assertThrows(
                StationFullException.class,
                () -> travel.finish(
                        destination,
                        startDate.plusMinutes(10),
                        new SingleSubscription()
                )
        );

        assertFalse(travel.isFinished());
        assertTrue(vehicle.isInUse());
    }

    @Test
    void shouldNotFinishTravelMoreThanOnce() {
        travel.finish(
                destination,
                startDate.plusMinutes(10),
                new SingleSubscription()
        );

        assertThrows(
                NoTravelInProgressException.class,
                () -> travel.finish(
                        origin,
                        startDate.plusMinutes(20),
                        new SingleSubscription()
                )
        );
    }

    @Test
    void shouldCalculateDurationUsingWholeMinutes() {
        travel.finish(
                destination,
                startDate.plusMinutes(10).plusSeconds(45),
                new SingleSubscription()
        );

        assertEquals(10, travel.getDurationInMinutes());
    }

    @Test
    void shouldCalculatePriceForZeroWholeMinutes() {
        travel.finish(
                destination,
                startDate.plusSeconds(30),
                new SingleSubscription()
        );

        assertEquals(1.0, travel.getPrice(), 0.001);
    }
}
