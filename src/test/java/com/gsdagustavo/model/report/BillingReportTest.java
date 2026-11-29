package com.gsdagustavo.model.report;

import com.gsdagustavo.model.exception.InvalidDateException;
import com.gsdagustavo.model.station.Station;
import com.gsdagustavo.model.subscription.SingleSubscription;
import com.gsdagustavo.model.travel.Travel;
import com.gsdagustavo.model.vehicle.MechanicalBicycle;
import com.gsdagustavo.model.vehicle.Vehicle;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class BillingReportTest {

    private BillingReport report;
    private LocalDate startDate;
    private LocalDate endDate;

    @BeforeEach
    void setUp() {
        startDate = LocalDate.of(2026, 11, 1);
        endDate = LocalDate.of(2026, 11, 30);

        report = new BillingReport(startDate, endDate);
    }

    @Test
    void shouldCreateReportSuccessfully() {
        assertEquals(0, report.getTotalTravelCount());
        assertEquals(0.0, report.getTotalAmount(), 0.001);
        assertTrue(report.getLines().isEmpty());
    }

    @Test
    void shouldNotCreateReportWithNullStartDate() {
        assertThrows(
                InvalidDateException.class,
                () -> new BillingReport(null, endDate)
        );
    }

    @Test
    void shouldNotCreateReportWithNullEndDate() {
        assertThrows(
                InvalidDateException.class,
                () -> new BillingReport(startDate, null)
        );
    }

    @Test
    void shouldNotCreateReportWhenEndDateIsBeforeStartDate() {
        assertThrows(
                InvalidDateException.class,
                () -> new BillingReport(endDate, startDate)
        );
    }

    @Test
    void shouldAcceptTravelOnStartDate() {
        Travel travel = createFinishedTravel(
                "B001",
                LocalDateTime.of(2026, 11, 1, 10, 0)
        );

        assertTrue(report.isInPeriod(travel));
    }

    @Test
    void shouldAcceptTravelOnEndDate() {
        Travel travel = createFinishedTravel(
                "B001",
                LocalDateTime.of(2026, 11, 30, 10, 0)
        );

        assertTrue(report.isInPeriod(travel));
    }

    @Test
    void shouldAcceptTravelInsidePeriod() {
        Travel travel = createFinishedTravel(
                "B001",
                LocalDateTime.of(2026, 11, 15, 10, 0)
        );

        assertTrue(report.isInPeriod(travel));
    }

    @Test
    void shouldRejectTravelBeforePeriod() {
        Travel travel = createFinishedTravel(
                "B001",
                LocalDateTime.of(2026, 10, 31, 10, 0)
        );

        assertFalse(report.isInPeriod(travel));
    }

    @Test
    void shouldRejectTravelAfterPeriod() {
        Travel travel = createFinishedTravel(
                "B001",
                LocalDateTime.of(2026, 12, 1, 10, 0)
        );

        assertFalse(report.isInPeriod(travel));
    }

    @Test
    void shouldRejectNullTravel() {
        assertFalse(report.isInPeriod(null));
    }

    @Test
    void shouldRejectUnfinishedTravel() {
        Vehicle vehicle = new MechanicalBicycle("B001", "Urban");
        Station origin = new Station("Central", 5);

        Travel travel = new Travel(
                vehicle,
                origin,
                LocalDateTime.of(2026, 11, 15, 10, 0)
        );

        assertFalse(report.isInPeriod(travel));
    }

    @Test
    void shouldAddFinishedTravelToReport() {
        Travel travel = createFinishedTravel(
                "B001",
                LocalDateTime.of(2026, 11, 15, 10, 0)
        );

        report.addTravel(travel);

        assertEquals(1, report.getTotalTravelCount());
        assertEquals(2.50, report.getTotalAmount(), 0.001);
        assertEquals(1, report.getLines().size());
    }

    @Test
    void shouldGroupTravelsOfSameVehicleType() {
        Travel firstTravel = createFinishedTravel(
                "B001",
                LocalDateTime.of(2026, 11, 10, 10, 0)
        );

        Travel secondTravel = createFinishedTravel(
                "B002",
                LocalDateTime.of(2026, 11, 15, 10, 0)
        );

        report.addTravel(firstTravel);
        report.addTravel(secondTravel);

        assertEquals(2, report.getTotalTravelCount());
        assertEquals(5.00, report.getTotalAmount(), 0.001);
        assertEquals(1, report.getLines().size());
        assertEquals(2, report.getLines().getFirst().getTravelCount());
    }

    @Test
    void shouldNotAddTravelOutsideReportPeriod() {
        Travel travel = createFinishedTravel(
                "B001",
                LocalDateTime.of(2026, 10, 31, 10, 0)
        );

        assertThrows(
                InvalidDateException.class,
                () -> report.addTravel(travel)
        );

        assertEquals(0, report.getTotalTravelCount());
        assertEquals(0.0, report.getTotalAmount(), 0.001);
    }

    @Test
    void shouldNotAddUnfinishedTravel() {
        Vehicle vehicle = new MechanicalBicycle("B001", "Urban");
        Station origin = new Station("Central", 5);

        Travel travel = new Travel(
                vehicle,
                origin,
                LocalDateTime.of(2026, 11, 15, 10, 0)
        );

        assertThrows(
                InvalidDateException.class,
                () -> report.addTravel(travel)
        );

        assertEquals(0, report.getTotalTravelCount());
    }

    private Travel createFinishedTravel(String code, LocalDateTime endDate) {
        Vehicle vehicle = new MechanicalBicycle(code, "Urban");
        Station origin = new Station("Central", 5);
        Station destination = new Station("University", 5);

        origin.storeVehicle(vehicle);
        origin.takeVehicle(code);

        Travel travel = new Travel(
                vehicle,
                origin,
                endDate.minusMinutes(10)
        );

        travel.finish(destination, endDate, new SingleSubscription());

        return travel;
    }
}
