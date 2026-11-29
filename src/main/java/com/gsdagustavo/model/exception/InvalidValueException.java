package com.gsdagustavo.model.exception;

/**
 * Thrown when a value is missing or invalid.
 */
public class InvalidValueException extends GiroBluException {
    /**
     * @param message the error message shown to the user
     */
    public InvalidValueException(String message) {
        super(message);
    }
}
