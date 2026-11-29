package com.gsdagustavo.model.report;

import com.gsdagustavo.model.exception.InvalidDateException;
import com.gsdagustavo.model.travel.Travel;
import com.gsdagustavo.model.util.MoneyUtils;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Revenue report for a period: number of trips and amount earned, per vehicle type and in total.
 */
public class BillingReport {
    private final LocalDate startDate;
    private final LocalDate endDate;
    private final List<BillingReportLine> lines;
    private int totalTravelCount;
    private double totalAmount;

    /**
     * Creates an empty report.
     *
     * @param startDate the first day of the period
     * @param endDate   the last day of the period
     * @throws InvalidDateException if a date is null or the end is before the start
     */
    public BillingReport(LocalDate startDate, LocalDate endDate) {
        if (startDate == null || endDate == null) {
            throw new InvalidDateException("As datas inicial e final são obrigatórias.");
        }
        if (endDate.isBefore(startDate)) {
            throw new InvalidDateException("A data final não pode ser anterior à data inicial.");
        }
        this.startDate = startDate;
        this.endDate = endDate;
        this.lines = new ArrayList<>();
        this.totalTravelCount = 0;
        this.totalAmount = 0;
    }

    /**
     * Checks if a trip ended inside the period.
     *
     * @param travel the trip
     * @return true if the trip is finished and ended inside the period
     */
    public boolean isInPeriod(Travel travel) {
        if (travel == null || !travel.isFinished()) {
            return false;
        }
        final var travelDate = travel.getEndDate().toLocalDate();
        return !travelDate.isBefore(startDate) && !travelDate.isAfter(endDate);
    }

    /**
     * Adds a trip to the report.
     *
     * @param travel the trip
     * @throws InvalidDateException if the trip is not in the period
     */
    public void addTravel(Travel travel) throws InvalidDateException {
        if (!isInPeriod(travel)) {
            throw new InvalidDateException("A viagem não foi encerrada dentro do período do relatório.");
        }

        final var typeName = travel.getVehicle().getTypeName();
        BillingReportLine line = null;
        for (final var it : lines) {
            if (it.getVehicleTypeName().equals(typeName)) {
                line = it;
            }
        }
        if (line == null) {
            line = new BillingReportLine(typeName);
            lines.add(line);
        }

        line.addTravel(travel.getPrice());
        this.totalTravelCount++;
        this.totalAmount = MoneyUtils.round(totalAmount + travel.getPrice());
    }

    /**
     * @return the first day of the period
     */
    public LocalDate getStartDate() {
        return startDate;
    }

    /**
     * @return the last day of the period
     */
    public LocalDate getEndDate() {
        return endDate;
    }

    /**
     * @return one line per vehicle type
     */
    public List<BillingReportLine> getLines() {
        return lines;
    }

    /**
     * @return the total number of trips
     */
    public int getTotalTravelCount() {
        return totalTravelCount;
    }

    /**
     * @return the total amount earned
     */
    public double getTotalAmount() {
        return totalAmount;
    }
}
