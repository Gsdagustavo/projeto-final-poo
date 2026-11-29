package com.gsdagustavo.model.exception;

/**
 * Thrown when trying to recharge a vehicle that is in use.
 */
public class VehicleNotAvailableForRechargingException extends GiroBluException {
    /**
     * @param message the error message shown to the user
     */
    public VehicleNotAvailableForRechargingException(String message) {
        super(message);
    }
}
