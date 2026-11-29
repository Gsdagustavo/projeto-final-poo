package com.gsdagustavo.model.exception;

/**
 * Thrown when there is no trip in progress to finish.
 */
public class NoTravelInProgressException extends GiroBluException {
    /**
     * @param message the error message shown to the user
     */
    public NoTravelInProgressException(String message) {
        super(message);
    }
}
