package com.gsdagustavo.model.exception;

/**
 * Thrown when trying to finish the use of a vehicle that is not in use.
 */
public class VehicleNotInUseException extends GiroBluException {
    /**
     * @param message the error message shown to the user
     */
    public VehicleNotInUseException(String message) {
        super(message);
    }
}
