package com.gsdagustavo.model.subscription;

import com.gsdagustavo.model.vehicle.Vehicle;

/**
 * Monthly plan: no unlocking fee and the first 15 minutes of each trip are free.
 */
public class MonthlySubscription extends Subscription {
    public static final int FREE_MINUTES = 15;

    @Override
    protected double calculatePrice(Vehicle vehicle, long minutes) {
        long chargedMinutes = minutes - FREE_MINUTES;
        if (chargedMinutes < 0) {
            chargedMinutes = 0;
        }
        return chargedMinutes * vehicle.getCostPerMinuteUsed();
    }

    @Override
    public String getName() {
        return "Mensal";
    }
}
