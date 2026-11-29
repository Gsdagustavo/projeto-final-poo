package com.gsdagustavo.model.exception;

/**
 * Base class for all business rule errors.
 */
public class GiroBluException extends RuntimeException {
    /**
     * @param message the error message shown to the user
     */
    public GiroBluException(String message) {
        super(message);
    }
}
