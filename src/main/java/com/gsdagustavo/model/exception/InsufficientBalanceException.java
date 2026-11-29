package com.gsdagustavo.model.exception;

/**
 * Thrown when the user does not have enough balance to start a trip.
 */
public class InsufficientBalanceException extends GiroBluException {
    /**
     * @param message the error message shown to the user
     */
    public InsufficientBalanceException(String message) {
        super(message);
    }
}
