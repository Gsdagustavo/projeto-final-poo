package com.gsdagustavo.model.exception;

/**
 * Thrown when a station, vehicle or user is already registered.
 */
public class DuplicateRegistrationException extends GiroBluException {
    /**
     * @param message the error message shown to the user
     */
    public DuplicateRegistrationException(String message) {
        super(message);
    }
}
