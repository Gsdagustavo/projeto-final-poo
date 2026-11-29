package com.gsdagustavo.model.travel;

import com.gsdagustavo.model.exception.InvalidDateException;
import com.gsdagustavo.model.exception.InvalidValueException;
import com.gsdagustavo.model.exception.NoTravelInProgressException;
import com.gsdagustavo.model.exception.StationFullException;
import com.gsdagustavo.model.statement.StatementEntry;
import com.gsdagustavo.model.station.Station;
import com.gsdagustavo.model.subscription.Subscription;
import com.gsdagustavo.model.vehicle.Vehicle;

import java.io.Serializable;
import java.time.Duration;
import java.time.LocalDateTime;

/**
 * A trip with a vehicle, from one station to another.
 */
public class Travel implements StatementEntry, Serializable {
    private final Vehicle vehicle;
    private final Station originStation;
    private final LocalDateTime startDate;
    private Station destinationStation;
    private LocalDateTime endDate;
    private long durationInMinutes;
    private double price;

    /**
     * Creates a trip in progress.
     *
     * @param vehicle       the unlocked vehicle
     * @param originStation the station where the trip starts
     * @param startDate     the start date and time
     * @throws InvalidValueException if the vehicle or station is null
     * @throws InvalidDateException  if the start date is null
     */
    public Travel(Vehicle vehicle, Station originStation, LocalDateTime startDate) {
        if (vehicle == null) {
            throw new InvalidValueException("O veículo da viagem é obrigatório.");
        }
        if (originStation == null) {
            throw new InvalidValueException("A estação de origem é obrigatória.");
        }
        if (startDate == null) {
            throw new InvalidDateException("A data e hora de início são obrigatórias.");
        }
        this.vehicle = vehicle;
        this.originStation = originStation;
        this.startDate = startDate;
    }

    /**
     * Finishes the trip. Calculates the duration and price, and parks the vehicle in the destination station.
     *
     * @param destinationStation the station where the vehicle is returned
     * @param endDate            the end date and time
     * @param subscription       the user plan, used to calculate the price
     * @throws NoTravelInProgressException if the trip is already finished
     * @throws InvalidValueException       if the station or plan is null
     * @throws InvalidDateException        if the end date is not after the start date
     * @throws StationFullException        if the destination station is full
     */
    public void finish(Station destinationStation, LocalDateTime endDate, Subscription subscription) throws InvalidDateException, StationFullException {
        if (isFinished()) {
            throw new NoTravelInProgressException("A viagem já foi encerrada.");
        }
        if (destinationStation == null) {
            throw new InvalidValueException("A estação de destino é obrigatória.");
        }
        if (subscription == null) {
            throw new InvalidValueException("O plano do usuário é obrigatório.");
        }
        if (endDate == null || !endDate.isAfter(startDate)) {
            throw new InvalidDateException("A data e hora de término devem ser posteriores ao início da viagem.");
        }
        if (destinationStation.isFull()) {
            throw new StationFullException("A estação " + destinationStation.getName() + " está lotada.");
        }

        final var minutes = Duration.between(startDate, endDate).toMinutes();
        final var priceToPay = subscription.calculatePriceToPay(vehicle, minutes);

        vehicle.finishUse(minutes);
        destinationStation.storeVehicle(vehicle);

        this.destinationStation = destinationStation;
        this.endDate = endDate;
        this.durationInMinutes = minutes;
        this.price = priceToPay;
    }

    /**
     * @return true if the trip is finished
     */
    public boolean isFinished() {
        return endDate != null;
    }

    /**
     * @return the vehicle used
     */
    public Vehicle getVehicle() {
        return vehicle;
    }

    /**
     * @return the start station
     */
    public Station getOriginStation() {
        return originStation;
    }

    /**
     * @return the end station, or null if the trip is in progress
     */
    public Station getDestinationStation() {
        return destinationStation;
    }

    /**
     * @return the start date and time
     */
    public LocalDateTime getStartDate() {
        return startDate;
    }

    /**
     * @return the end date and time, or null if the trip is in progress
     */
    public LocalDateTime getEndDate() {
        return endDate;
    }

    /**
     * @return the duration in minutes
     */
    public long getDurationInMinutes() {
        return durationInMinutes;
    }

    /**
     * @return the price charged
     */
    public double getPrice() {
        return price;
    }

    /**
     * @return the end date, since the trip shows in the statement when it ends
     */
    @Override
    public LocalDateTime getStatementDateTime() {
        return endDate;
    }

    /**
     * @return the price as a negative value, since a trip is a debit
     */
    @Override
    public double getStatementValue() {
        return -price;
    }

    @Override
    public String getStatementDescription() {
        return "Viagem - " + vehicle.getTypeName() + " " + vehicle.getCode() + " (" + durationInMinutes + " min)";
    }
}
