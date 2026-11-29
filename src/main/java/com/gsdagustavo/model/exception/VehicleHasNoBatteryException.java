package com.gsdagustavo.model.exception;

/**
 * Thrown when trying to recharge a vehicle that has no battery.
 */
public class VehicleHasNoBatteryException extends GiroBluException {
    /**
     * @param message the error message shown to the user
     */
    public VehicleHasNoBatteryException(String message) {
        super(message);
    }
}
