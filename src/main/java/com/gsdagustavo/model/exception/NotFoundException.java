package com.gsdagustavo.model.exception;

/**
 * Thrown when a station, vehicle or user is not found.
 */
public class NotFoundException extends GiroBluException {
    /**
     * @param message the error message shown to the user
     */
    public NotFoundException(String message) {
        super(message);
    }
}
