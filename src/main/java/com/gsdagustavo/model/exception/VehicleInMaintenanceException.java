package com.gsdagustavo.model.exception;

/**
 * Thrown when the vehicle is in maintenance and the action is not allowed.
 */
public class VehicleInMaintenanceException extends GiroBluException {
    /**
     * @param message the error message shown to the user
     */
    public VehicleInMaintenanceException(String message) {
        super(message);
    }
}
