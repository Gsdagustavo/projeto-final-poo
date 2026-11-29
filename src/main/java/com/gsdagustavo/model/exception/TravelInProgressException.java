package com.gsdagustavo.model.exception;

/**
 * Thrown when the user already has a trip in progress.
 */
public class TravelInProgressException extends GiroBluException {
    /**
     * @param message the error message shown to the user
     */
    public TravelInProgressException(String message) {
        super(message);
    }
}
