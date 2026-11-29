package com.gsdagustavo.model.exception;

/**
 * Thrown when a station has no free spots.
 */
public class StationFullException extends GiroBluException {
    /**
     * @param message the error message shown to the user
     */
    public StationFullException(String message) {
        super(message);
    }
}
