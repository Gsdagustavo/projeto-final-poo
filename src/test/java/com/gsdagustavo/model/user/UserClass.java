package com.gsdagustavo.model.user;

import com.gsdagustavo.model.exception.InsufficientBalanceException;
import com.gsdagustavo.model.exception.InvalidDateException;
import com.gsdagustavo.model.exception.InvalidValueException;
import com.gsdagustavo.model.exception.NoTravelInProgressException;
import com.gsdagustavo.model.exception.TravelInProgressException;
import com.gsdagustavo.model.exception.StationFullException;
import com.gsdagustavo.model.portfolio.CreditPortfolioRecharge;
import com.gsdagustavo.model.station.Station;
import com.gsdagustavo.model.subscription.SingleSubscription;
import com.gsdagustavo.model.travel.Travel;
import com.gsdagustavo.model.vehicle.MechanicalBicycle;
import com.gsdagustavo.model.vehicle.Vehicle;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    private User user;
    private Station origin;
    private Station destination;
    private LocalDateTime startDate;

    @BeforeEach
    void setUp() {
        user = new User("John Doe", "john@email.com", new SingleSubscription());

        origin = new Station("Central", 5);
        destination = new Station("University", 5);

        Vehicle vehicle = new MechanicalBicycle("B001", "Urban");
        startDate = LocalDateTime.of(2026, 11, 29, 10, 0);

        origin.storeVehicle(vehicle);
    }

    @Test
    void shouldNotCreateUserWithNullName() {
        assertThrows(
                InvalidValueException.class,
                () -> new User(null, "john@email.com", new SingleSubscription())
        );
    }

    @Test
    void shouldNotCreateUserWithBlankName() {
        assertThrows(
                InvalidValueException.class,
                () -> new User("   ", "john@email.com", new SingleSubscription())
        );
    }

    @Test
    void shouldNotCreateUserWithInvalidEmail() {
        assertThrows(
                InvalidValueException.class,
                () -> new User("John Doe", "invalid-email", new SingleSubscription())
        );
    }

    @Test
    void shouldNotCreateUserWithNullSubscription() {
        assertThrows(
                InvalidValueException.class,
                () -> new User("John Doe", "john@email.com", null)
        );
    }

    @Test
    void shouldRechargeCreditPortfolio() {
        CreditPortfolioRecharge recharge = user.recharge(startDate, 20.0);

        assertNotNull(recharge);
        assertEquals(20.0, user.getCreditPortfolio().getBalance());
        assertEquals(1, user.getCreditPortfolio().getRecharges().size());
    }

    @Test
    void shouldNotRechargeWithNullDate() {
        assertThrows(
                InvalidDateException.class,
                () -> user.recharge(null, 20.0)
        );
    }

    @Test
    void shouldNotRechargeWithInvalidValue() {
        assertThrows(
                InvalidValueException.class,
                () -> user.recharge(startDate, 0.0)
        );
    }

    @Test
    void shouldStartTravelSuccessfully() {
        user.recharge(startDate, 20.0);

        Travel travel = user.startTravel(origin, "B001", startDate);

        assertNotNull(travel);
        assertTrue(user.hasTravelInProgress());
        assertSame(travel, user.getCurrentTravel());
        assertEquals(0, origin.getVehicles().size());
    }

    @Test
    void shouldNotStartTravelWithNullOriginStation() {
        assertThrows(
                InvalidValueException.class,
                () -> user.startTravel(null, "B001", startDate)
        );
    }

    @Test
    void shouldNotStartTravelWithNullStartDate() {
        assertThrows(
                InvalidDateException.class,
                () -> user.startTravel(origin, "B001", null)
        );
    }

    @Test
    void shouldNotStartTravelWithInsufficientBalance() {
        assertThrows(
                InsufficientBalanceException.class,
                () -> user.startTravel(origin, "B001", startDate)
        );

        assertFalse(user.hasTravelInProgress());
    }

    @Test
    void shouldNotStartAnotherTravelWhileOneIsInProgress() {
        user.recharge(startDate, 20.0);
        user.startTravel(origin, "B001", startDate);

        assertThrows(
                TravelInProgressException.class,
                () -> user.startTravel(origin, "B001", startDate.plusMinutes(5))
        );
    }

    @Test
    void shouldFinishTravelSuccessfully() {
        user.recharge(startDate, 20.0);
        user.startTravel(origin, "B001", startDate);

        LocalDateTime endDate = startDate.plusMinutes(10);
        Travel finishedTravel = user.finishTravel(destination, endDate);

        assertNotNull(finishedTravel);
        assertTrue(finishedTravel.isFinished());
        assertFalse(user.hasTravelInProgress());
        assertNull(user.getCurrentTravel());
        assertEquals(1, user.getFinishedTravels().size());
        assertEquals(17.5, user.getCreditPortfolio().getBalance(), 0.001);
        assertEquals(1, destination.getVehicles().size());
    }

    @Test
    void shouldNotFinishTravelWhenThereIsNoTravelInProgress() {
        assertThrows(
                NoTravelInProgressException.class,
                () -> user.finishTravel(destination, startDate.plusMinutes(10))
        );
    }

    @Test
    void shouldKeepTravelInProgressWhenFinishingWithNullDestination() {
        user.recharge(startDate, 20.0);
        user.startTravel(origin, "B001", startDate);

        assertThrows(
                InvalidValueException.class,
                () -> user.finishTravel(null, startDate.plusMinutes(10))
        );

        assertTrue(user.hasTravelInProgress());
        assertEquals(0, user.getFinishedTravels().size());
    }

    @Test
    void shouldKeepTravelInProgressWhenFinishingWithInvalidDate() {
        user.recharge(startDate, 20.0);
        user.startTravel(origin, "B001", startDate);

        assertThrows(
                InvalidDateException.class,
                () -> user.finishTravel(destination, startDate)
        );

        assertTrue(user.hasTravelInProgress());
        assertEquals(0, user.getFinishedTravels().size());
    }

    @Test
    void shouldNotFinishTravelAtFullDestinationStation() {
        user.recharge(startDate, 20.0);
        user.startTravel(origin, "B001", startDate);

        for (int i = 0; i < 5; i++) {
            destination.storeVehicle(
                    new MechanicalBicycle("B00" + (i + 2), "Urban")
            );
        }

        assertThrows(
                StationFullException.class,
                () -> user.finishTravel(destination, startDate.plusMinutes(10))
        );

        assertTrue(user.hasTravelInProgress());
        assertEquals(0, user.getFinishedTravels().size());
    }

    @Test
    void shouldGenerateStatementInChronologicalOrder() {
        user.recharge(startDate, 20.0);

        user.startTravel(origin, "B001", startDate.plusHours(1));
        user.finishTravel(destination, startDate.plusHours(1).plusMinutes(10));

        user.recharge(startDate.plusHours(2), 5.0);

        var statement = user.getStatement();

        assertEquals(3, statement.size());

        assertEquals(startDate, statement.get(0).getDateTime());

        assertEquals(
                startDate.plusHours(1).plusMinutes(10),
                statement.get(1).getDateTime()
        );

        assertEquals(
                startDate.plusHours(2),
                statement.get(2).getDateTime()
        );
    }
}
