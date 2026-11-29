package com.gsdagustavo.model.exception;

/**
 * Thrown when a date is missing or invalid.
 */
public class InvalidDateException extends GiroBluException {
    /**
     * @param message the error message shown to the user
     */
    public InvalidDateException(String message) {
        super(message);
    }
}
