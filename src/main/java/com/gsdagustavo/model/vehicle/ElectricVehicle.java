package com.gsdagustavo.model.vehicle;

import com.gsdagustavo.model.exception.ElectricVehicleChargeTooLowException;
import com.gsdagustavo.model.exception.InvalidValueException;
import com.gsdagustavo.model.exception.VehicleNotAvailableForRechargingException;

/**
 * A vehicle with a battery, measured in percent.
 */
public abstract class ElectricVehicle extends Vehicle {
    /** Minimum battery needed to unlock the vehicle. */
    public static final int MINIMUM_BATTERY_PERCENTAGE_TO_UNLOCK = 20;
    /** Full battery. */
    public static final int FULL_BATTERY_PERCENTAGE = 100;

    private int batteryPercentage;

    /**
     * Creates an available electric vehicle.
     *
     * @param code              the vehicle code
     * @param model             the vehicle model
     * @param batteryPercentage the starting battery, from 0 to 100
     * @throws InvalidValueException if any value is invalid
     */
    public ElectricVehicle(String code, String model, int batteryPercentage) {
        super(code, model);
        if (batteryPercentage < 0 || batteryPercentage > FULL_BATTERY_PERCENTAGE) {
            throw new InvalidValueException("A carga da bateria deve estar entre 0% e 100%.");
        }
        this.batteryPercentage = batteryPercentage;
    }

    /**
     * @return the battery used per minute
     */
    public abstract int getBatteryUsagePercentagePerMinute();

    /**
     * @return the current battery, from 0 to 100
     */
    public int getBatteryPercentage() {
        return batteryPercentage;
    }

    /**
     * Checks if the vehicle can be unlocked, including the minimum battery.
     *
     * @throws ElectricVehicleChargeTooLowException if the battery is too low
     */
    @Override
    public void validateUnlock() {
        super.validateUnlock();
        if (batteryPercentage < MINIMUM_BATTERY_PERCENTAGE_TO_UNLOCK) {
            throw new ElectricVehicleChargeTooLowException("A carga do veículo está abaixo de " + MINIMUM_BATTERY_PERCENTAGE_TO_UNLOCK + "%, não é possível liberá-lo.");
        }
    }

    /**
     * Removes the battery used on the trip. The battery never goes below 0.
     *
     * @param minutes the trip duration in minutes
     */
    @Override
    protected void consumeEnergy(long minutes) {
        final var consumed = minutes * getBatteryUsagePercentagePerMinute();
        if (consumed >= batteryPercentage) {
            this.batteryPercentage = 0;
        } else {
            this.batteryPercentage = batteryPercentage - (int) consumed;
        }
    }

    /**
     * Recharges the battery to 100.
     *
     * @throws VehicleNotAvailableForRechargingException if the vehicle is in use
     */
    @Override
    public void rechargeBattery() throws VehicleNotAvailableForRechargingException {
        if (isInUse()) {
            throw new VehicleNotAvailableForRechargingException("Não é possível recarregar o veículo pois ele está em uso.");
        }
        this.batteryPercentage = FULL_BATTERY_PERCENTAGE;
    }

    /**
     * @return a text with the type, code, model and battery
     */
    @Override
    public String getDescription() {
        return super.getDescription() + " | bateria: " + batteryPercentage + "%";
    }
}
