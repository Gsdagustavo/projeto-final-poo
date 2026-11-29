package com.gsdagustavo.model.subscription;

import com.gsdagustavo.model.exception.InvalidValueException;
import com.gsdagustavo.model.util.MoneyUtils;
import com.gsdagustavo.model.vehicle.Vehicle;

import java.io.Serializable;

/**
 * A user plan. Each plan is a subclass with its own price rule.
 */
public abstract class Subscription implements Serializable {
    /**
     * Calculates the price of a trip, rounded to two decimals.
     *
     * @param vehicle the vehicle used
     * @param minutes the trip duration in minutes
     * @return the price to pay
     * @throws InvalidValueException if the vehicle is null or minutes is negative
     */
    public double calculatePriceToPay(Vehicle vehicle, long minutes) {
        if (vehicle == null) {
            throw new InvalidValueException("O veículo é obrigatório.");
        }
        if (minutes < 0) {
            throw new InvalidValueException("A duração da viagem não pode ser negativa.");
        }
        return MoneyUtils.round(calculatePrice(vehicle, minutes));
    }

    /**
     * Applies the plan price rule, without rounding.
     *
     * @param vehicle the vehicle used
     * @param minutes the trip duration in minutes
     * @return the price to pay
     */
    protected abstract double calculatePrice(Vehicle vehicle, long minutes);

    /**
     * @return the plan name
     */
    public abstract String getName();

    @Override
    public String toString() {
        return getName();
    }
}
