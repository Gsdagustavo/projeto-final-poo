package com.gsdagustavo.model.station;

import com.gsdagustavo.model.exception.InvalidValueException;
import com.gsdagustavo.model.exception.NotFoundException;
import com.gsdagustavo.model.exception.StationFullException;
import com.gsdagustavo.model.exception.VehicleAlreadyInUseException;
import com.gsdagustavo.model.vehicle.Vehicle;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * A station where vehicles are parked. It never holds more vehicles than its spots.
 */
public class Station implements Serializable {
    private final int vacancies;
    private final String name;
    private final List<Vehicle> vehicles;

    /**
     * Creates an empty station.
     *
     * @param name      the station name
     * @param vacancies the number of spots
     * @throws InvalidValueException if the name is empty or spots is not positive
     */
    public Station(String name, int vacancies) {
        if (name == null || name.isBlank()) {
            throw new InvalidValueException("O nome da estação é obrigatório.");
        }
        if (vacancies <= 0) {
            throw new InvalidValueException("A quantidade de vagas deve ser maior que zero.");
        }
        this.name = name.trim();
        this.vacancies = vacancies;
        this.vehicles = new ArrayList<>();
    }

    /**
     * @return the station name
     */
    public String getName() {
        return name;
    }

    /**
     * @return the total number of spots
     */
    public int getTotalVacancies() {
        return vacancies;
    }

    /**
     * @return the number of used spots
     */
    public int getOccupiedVacancies() {
        return vehicles.size();
    }

    /**
     * @return the number of free spots
     */
    public int getAvailableVacancies() {
        return vacancies - vehicles.size();
    }

    /**
     * @return true if there are no free spots
     */
    public boolean isFull() {
        return vehicles.size() >= vacancies;
    }

    /**
     * @return all vehicles parked in the station
     */
    public List<Vehicle> getVehicles() {
        return vehicles;
    }

    /**
     * @return the vehicles in the station that are available
     */
    public List<Vehicle> getAvailableVehicles() {
        final var availableVehicles = new ArrayList<Vehicle>();
        for (final var it : vehicles) {
            if (it.isAvailable()) {
                availableVehicles.add(it);
            }
        }
        return availableVehicles;
    }

    /**
     * Finds a vehicle in the station.
     *
     * @param vehicleCode the vehicle code
     * @return the vehicle, or null if it is not in the station
     */
    public Vehicle findVehicle(String vehicleCode) {
        if (vehicleCode == null) {
            return null;
        }
        for (final var it : vehicles) {
            if (it.getCode().equals(vehicleCode.trim())) {
                return it;
            }
        }
        return null;
    }

    /**
     * Unlocks a vehicle and removes it from the station.
     *
     * @param vehicleCode the vehicle code
     * @return the unlocked vehicle
     * @throws NotFoundException if the vehicle is not in the station
     */
    public Vehicle takeVehicle(String vehicleCode) throws NotFoundException {
        final var vehicle = findVehicle(vehicleCode);
        if (vehicle == null) {
            throw new NotFoundException("O veículo " + vehicleCode + " não está na estação " + name + ".");
        }
        vehicle.unlock();
        vehicles.remove(vehicle);
        return vehicle;
    }

    /**
     * Parks a vehicle in the station. Does nothing if it is already there.
     *
     * @param vehicle the vehicle to park
     * @throws InvalidValueException        if the vehicle is null
     * @throws VehicleAlreadyInUseException if the vehicle is in use
     * @throws StationFullException         if there are no free spots
     */
    public void storeVehicle(Vehicle vehicle) throws StationFullException, VehicleAlreadyInUseException {
        if (vehicle == null) {
            throw new InvalidValueException("O veículo é obrigatório.");
        }
        if (vehicles.contains(vehicle)) {
            return;
        }
        if (vehicle.isInUse()) {
            throw new VehicleAlreadyInUseException("Um veículo em uso não pode ser guardado na estação.");
        }
        if (isFull()) {
            throw new StationFullException("A estação " + name + " está lotada.");
        }
        vehicles.add(vehicle);
    }
}
