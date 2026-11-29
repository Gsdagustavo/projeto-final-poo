package com.gsdagustavo.model.system;

import com.gsdagustavo.model.exception.DuplicateRegistrationException;
import com.gsdagustavo.model.exception.InvalidValueException;
import com.gsdagustavo.model.exception.NotFoundException;
import com.gsdagustavo.model.portfolio.CreditPortfolioRecharge;
import com.gsdagustavo.model.report.BillingReport;
import com.gsdagustavo.model.statement.StatementLine;
import com.gsdagustavo.model.station.Station;
import com.gsdagustavo.model.subscription.Subscription;
import com.gsdagustavo.model.travel.Travel;
import com.gsdagustavo.model.user.User;
import com.gsdagustavo.model.vehicle.Vehicle;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Main class of the business layer. Keeps the stations and users and has all the actions used by the screens.
 */
public record GiroBluSystem(List<Station> stations, List<User> users) {
    /**
     * Creates an empty system.
     */
    public GiroBluSystem() {
        this(new ArrayList<>(), new ArrayList<>());
    }

    /**
     * Creates a system with existing data, like the data loaded from files.
     *
     * @param stations the stations
     * @param users    the users
     */
    public GiroBluSystem {
    }

    /**
     * @return all stations
     */
    @Override
    public List<Station> stations() {
        return stations;
    }

    /**
     * @return all users
     */
    @Override
    public List<User> users() {
        return users;
    }

    /**
     * Registers a new station.
     *
     * @param name      the station name
     * @param vacancies the number of spots
     * @return the new station
     * @throws DuplicateRegistrationException if a station with this name already exists
     */
    public Station registerStation(String name, int vacancies) throws DuplicateRegistrationException {
        final var station = new Station(name, vacancies);
        if (findStationOrNull(station.getName()) != null) {
            throw new DuplicateRegistrationException("Já existe uma estação com o nome " + station.getName() + ".");
        }
        stations.add(station);
        return station;
    }

    /**
     * Registers a new vehicle in a station.
     *
     * @param vehicle     the vehicle
     * @param stationName the station name
     * @throws InvalidValueException          if the vehicle is null
     * @throws DuplicateRegistrationException if a vehicle with this code already exists
     */
    public void registerVehicle(Vehicle vehicle, String stationName) throws DuplicateRegistrationException {
        if (vehicle == null) {
            throw new InvalidValueException("O veículo é obrigatório.");
        }
        if (findVehicleOrNull(vehicle.getCode()) != null) {
            throw new DuplicateRegistrationException("Já existe um veículo com o código " + vehicle.getCode() + ".");
        }
        final var station = findStation(stationName);
        station.storeVehicle(vehicle);
    }

    /**
     * Registers a new user.
     *
     * @param name         the user name
     * @param email        the user email
     * @param subscription the user plan
     * @return the new user
     * @throws DuplicateRegistrationException if a user with this email already exists
     */
    public User registerUser(String name, String email, Subscription subscription) throws DuplicateRegistrationException {
        final var user = new User(name, email, subscription);
        if (findUserOrNull(user.getEmail()) != null) {
            throw new DuplicateRegistrationException("Já existe um usuário com o e-mail " + user.getEmail() + ".");
        }
        users.add(user);
        return user;
    }

    /**
     * Finds a station by name.
     *
     * @param name the station name
     * @return the station
     * @throws NotFoundException if the station does not exist
     */
    public Station findStation(String name) throws NotFoundException {
        final var station = findStationOrNull(name);
        if (station == null) {
            throw new NotFoundException("Estação " + name + " não encontrada.");
        }
        return station;
    }

    /**
     * Finds a user by email.
     *
     * @param email the user email
     * @return the user
     * @throws NotFoundException if the user does not exist
     */
    public User findUser(String email) throws NotFoundException {
        final var user = findUserOrNull(email);
        if (user == null) {
            throw new NotFoundException("Usuário com e-mail " + email + " não encontrado.");
        }
        return user;
    }

    /**
     * Finds a vehicle by code, in the stations or in trips in progress.
     *
     * @param code the vehicle code
     * @return the vehicle
     * @throws NotFoundException if the vehicle does not exist
     */
    public Vehicle findVehicle(String code) throws NotFoundException {
        final var vehicle = findVehicleOrNull(code);
        if (vehicle == null) {
            throw new NotFoundException("Veículo " + code + " não encontrado.");
        }
        return vehicle;
    }

    /**
     * Adds credits to a user wallet.
     *
     * @param email       the user email
     * @param rechargedAt the date and time of the recharge
     * @param value       the amount
     * @return the recharge
     */
    public CreditPortfolioRecharge rechargeUserCredits(String email, LocalDateTime rechargedAt, double value) {
        return findUser(email).recharge(rechargedAt, value);
    }

    /**
     * Starts a trip.
     *
     * @param email       the user email
     * @param vehicleCode the vehicle code
     * @param stationName the station where the vehicle is
     * @param startDate   the start date and time
     * @return the started trip
     */
    public Travel startTravel(String email, String vehicleCode, String stationName, LocalDateTime startDate) {
        final var user = findUser(email);
        final var station = findStation(stationName);
        return user.startTravel(station, vehicleCode, startDate);
    }

    /**
     * Finishes the trip in progress of a user.
     *
     * @param email       the user email
     * @param stationName the station where the vehicle is returned
     * @param endDate     the end date and time
     * @return the finished trip
     */
    public Travel finishTravel(String email, String stationName, LocalDateTime endDate) {
        final var user = findUser(email);
        final var station = findStation(stationName);
        return user.finishTravel(station, endDate);
    }

    /**
     * Sends a vehicle to maintenance.
     *
     * @param vehicleCode the vehicle code
     */
    public void sendVehicleToMaintenance(String vehicleCode) {
        findVehicle(vehicleCode).sendToMaintenance();
    }

    /**
     * Returns a vehicle from maintenance.
     *
     * @param vehicleCode the vehicle code
     */
    public void returnVehicleFromMaintenance(String vehicleCode) {
        findVehicle(vehicleCode).returnFromMaintenance();
    }

    /**
     * Recharges the battery of a vehicle.
     *
     * @param vehicleCode the vehicle code
     */
    public void rechargeVehicleBattery(String vehicleCode) {
        findVehicle(vehicleCode).rechargeBattery();
    }

    /**
     * @param stationName the station name
     * @return the available vehicles in the station
     */
    public List<Vehicle> getAvailableVehicles(String stationName) {
        return findStation(stationName).getAvailableVehicles();
    }

    /**
     * @param email the user email
     * @return the user statement
     */
    public List<StatementLine> getStatement(String email) {
        return findUser(email).getStatement();
    }

    /**
     * Builds the revenue report with all trips that ended in the period.
     *
     * @param startDate the first day of the period
     * @param endDate   the last day of the period
     * @return the report
     */
    public BillingReport getBillingReport(LocalDate startDate, LocalDate endDate) {
        final var report = new BillingReport(startDate, endDate);
        for (final var user : users) {
            for (final var travel : user.getFinishedTravels()) {
                if (report.isInPeriod(travel)) {
                    report.addTravel(travel);
                }
            }
        }
        return report;
    }

    private Station findStationOrNull(String name) {
        if (name == null) {
            return null;
        }
        for (final var it : stations) {
            if (it.getName().equalsIgnoreCase(name.trim())) {
                return it;
            }
        }
        return null;
    }

    private User findUserOrNull(String email) {
        if (email == null) {
            return null;
        }
        for (final var it : users) {
            if (it.getEmail().equalsIgnoreCase(email.trim())) {
                return it;
            }
        }
        return null;
    }

    private Vehicle findVehicleOrNull(String code) {
        if (code == null) {
            return null;
        }
        for (final var station : stations) {
            final var vehicle = station.findVehicle(code);
            if (vehicle != null) {
                return vehicle;
            }
        }
        for (final var user : users) {
            if (user.hasTravelInProgress() && user.getCurrentTravel().getVehicle().getCode().equals(code.trim())) {
                return user.getCurrentTravel().getVehicle();
            }
        }
        return null;
    }
}
