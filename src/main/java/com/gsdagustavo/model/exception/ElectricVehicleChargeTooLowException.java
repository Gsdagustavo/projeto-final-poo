package com.gsdagustavo.model.exception;

/**
 * Thrown when an electric vehicle has too little battery to be unlocked.
 */
public class ElectricVehicleChargeTooLowException extends GiroBluException {
    /**
     * @param message the error message shown to the user
     */
    public ElectricVehicleChargeTooLowException(String message) {
        super(message);
    }
}
