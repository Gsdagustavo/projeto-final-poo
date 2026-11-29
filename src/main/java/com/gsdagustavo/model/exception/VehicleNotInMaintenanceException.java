package com.gsdagustavo.model.exception;

/**
 * Thrown when trying to return a vehicle that is not in maintenance.
 */
public class VehicleNotInMaintenanceException extends GiroBluException {
    /**
     * @param message the error message shown to the user
     */
    public VehicleNotInMaintenanceException(String message) {
        super(message);
    }
}
