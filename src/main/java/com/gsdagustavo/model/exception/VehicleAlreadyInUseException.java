package com.gsdagustavo.model.exception;

/**
 * Thrown when the vehicle is in use and the action is not allowed.
 */
public class VehicleAlreadyInUseException extends GiroBluException {
    /**
     * @param message the error message shown to the user
     */
    public VehicleAlreadyInUseException(String message) {
        super(message);
    }
}
