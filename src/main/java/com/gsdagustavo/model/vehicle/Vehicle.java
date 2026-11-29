package com.gsdagustavo.model.vehicle;

import com.gsdagustavo.model.exception.InvalidValueException;
import com.gsdagustavo.model.exception.VehicleAlreadyInUseException;
import com.gsdagustavo.model.exception.VehicleHasNoBatteryException;
import com.gsdagustavo.model.exception.VehicleInMaintenanceException;
import com.gsdagustavo.model.exception.VehicleNotInMaintenanceException;
import com.gsdagustavo.model.exception.VehicleNotInUseException;

import java.io.Serializable;

/**
 * A vehicle of the fleet. Each vehicle type is a subclass that sets its name and prices.
 */
public abstract class Vehicle implements Serializable {
    private final String code;
    private final String model;
    private VehicleStatus vehicleStatus;

    /**
     * Creates an available vehicle.
     *
     * @param code  the vehicle code
     * @param model the vehicle model
     * @throws InvalidValueException if the code or model is empty
     */
    public Vehicle(String code, String model) {
        if (code == null || code.isBlank()) {
            throw new InvalidValueException("O código do veículo é obrigatório.");
        }
        if (model == null || model.isBlank()) {
            throw new InvalidValueException("O modelo do veículo é obrigatório.");
        }
        this.code = code.trim();
        this.model = model.trim();
        this.vehicleStatus = VehicleStatus.AVAILABLE;
    }

    /**
     * @return the name of the vehicle type
     */
    public abstract String getTypeName();

    /**
     * @return the fee charged once per trip
     */
    public abstract double getUnlockingFee();

    /**
     * @return the price per minute of use
     */
    public abstract double getCostPerMinuteUsed();

    /**
     * @return the vehicle code
     */
    public String getCode() {
        return code;
    }

    /**
     * @return the vehicle model
     */
    public String getModel() {
        return model;
    }

    /**
     * @return the current status
     */
    public VehicleStatus getVehicleStatus() {
        return vehicleStatus;
    }

    /**
     * @return true if the vehicle is in use
     */
    public boolean isInUse() {
        return vehicleStatus == VehicleStatus.IN_USE;
    }

    /**
     * @return true if the vehicle is available
     */
    public boolean isAvailable() {
        return vehicleStatus == VehicleStatus.AVAILABLE;
    }

    /**
     * @return true if the vehicle is in maintenance
     */
    public boolean isInMaintenance() {
        return vehicleStatus == VehicleStatus.IN_MAINTENANCE;
    }

    /**
     * @return true if the student discount applies to this vehicle
     */
    public boolean acceptsStudentDiscount() {
        return true;
    }

    /**
     * Calculates the full price of a trip: unlocking fee plus minutes times the price per minute.
     *
     * @param minutes the trip duration in minutes
     * @return the full price
     * @throws InvalidValueException if minutes is negative
     */
    public double calculateFullPrice(long minutes) {
        if (minutes < 0) {
            throw new InvalidValueException("A duração da viagem não pode ser negativa.");
        }
        return getUnlockingFee() + minutes * getCostPerMinuteUsed();
    }

    /**
     * Checks if the vehicle can be unlocked.
     *
     * @throws VehicleInMaintenanceException if the vehicle is in maintenance
     * @throws VehicleAlreadyInUseException  if the vehicle is in use
     */
    public void validateUnlock() throws VehicleInMaintenanceException, VehicleAlreadyInUseException {
        if (isInMaintenance()) {
            throw new VehicleInMaintenanceException("O veículo está em manutenção.");
        }
        if (isInUse()) {
            throw new VehicleAlreadyInUseException("O veículo já está em uso por outra pessoa.");
        }
    }

    /**
     * Unlocks the vehicle for a trip. The vehicle becomes in use.
     */
    public void unlock() {
        validateUnlock();
        this.vehicleStatus = VehicleStatus.IN_USE;
    }

    /**
     * Ends the use of the vehicle. Uses battery if needed and makes the vehicle available.
     *
     * @param minutes the trip duration in minutes
     * @throws VehicleNotInUseException if the vehicle is not in use
     * @throws InvalidValueException    if minutes is negative
     */
    public void finishUse(long minutes) throws VehicleNotInUseException {
        if (!isInUse()) {
            throw new VehicleNotInUseException("O veículo não está em uso.");
        }
        if (minutes < 0) {
            throw new InvalidValueException("A duração da viagem não pode ser negativa.");
        }
        consumeEnergy(minutes);
        this.vehicleStatus = VehicleStatus.AVAILABLE;
    }

    /**
     * Uses the energy spent on a trip. Does nothing for vehicles without battery.
     *
     * @param minutes the trip duration in minutes
     */
    protected void consumeEnergy(long minutes) {
    }

    /**
     * Recharges the battery. Vehicles without battery cannot be recharged.
     *
     * @throws VehicleHasNoBatteryException always
     */
    public void rechargeBattery() throws VehicleHasNoBatteryException {
        throw new VehicleHasNoBatteryException("O veículo " + code + " não possui bateria.");
    }

    /**
     * Sends the vehicle to maintenance.
     *
     * @throws VehicleAlreadyInUseException  if the vehicle is in use
     * @throws VehicleInMaintenanceException if the vehicle is already in maintenance
     */
    public void sendToMaintenance() throws VehicleAlreadyInUseException, VehicleInMaintenanceException {
        if (isInUse()) {
            throw new VehicleAlreadyInUseException("Não é possível enviar para manutenção um veículo em uso.");
        }
        if (isInMaintenance()) {
            throw new VehicleInMaintenanceException("O veículo já está em manutenção.");
        }
        this.vehicleStatus = VehicleStatus.IN_MAINTENANCE;
    }

    /**
     * Returns the vehicle from maintenance. The vehicle becomes available.
     *
     * @throws VehicleNotInMaintenanceException if the vehicle is not in maintenance
     */
    public void returnFromMaintenance() throws VehicleNotInMaintenanceException {
        if (!isInMaintenance()) {
            throw new VehicleNotInMaintenanceException("O veículo não está em manutenção.");
        }
        this.vehicleStatus = VehicleStatus.AVAILABLE;
    }

    /**
     * @return a text with the type, code and model
     */
    public String getDescription() {
        return getTypeName() + " | código: " + code + " | modelo: " + model;
    }
}
