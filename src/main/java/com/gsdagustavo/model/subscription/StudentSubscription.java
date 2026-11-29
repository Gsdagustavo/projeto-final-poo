package com.gsdagustavo.model.subscription;

import com.gsdagustavo.model.vehicle.Vehicle;

/**
 * Student plan: 50% off the trip price, except for vehicles without student discount.
 */
public class StudentSubscription extends Subscription {
    public static final double DISCOUNT_PERCENTAGE = 0.5;

    @Override
    protected double calculatePrice(Vehicle vehicle, long minutes) {
        final var fullPrice = vehicle.calculateFullPrice(minutes);
        if (vehicle.acceptsStudentDiscount()) {
            return fullPrice * (1 - DISCOUNT_PERCENTAGE);
        }
        return fullPrice;
    }

    @Override
    public String getName() {
        return "Universitário";
    }
}
