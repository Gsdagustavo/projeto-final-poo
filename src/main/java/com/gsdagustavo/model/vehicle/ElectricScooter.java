package com.gsdagustavo.model.vehicle;

/**
 * Electric scooter. Uses 2% of battery per minute and has no student discount.
 */
public class ElectricScooter extends ElectricVehicle {
    public static final double UNLOCKING_FEE = 3.0;
    public static final double COST_PER_MINUTE_USED = 0.40;
    public static final int BATTERY_USAGE_PERCENTAGE_PER_MINUTE = 2;

    /**
     * @param code              the vehicle code
     * @param model             the vehicle model
     * @param batteryPercentage the starting battery, from 0 to 100
     */
    public ElectricScooter(String code, String model, int batteryPercentage) {
        super(code, model, batteryPercentage);
    }

    @Override
    public String getTypeName() {
        return "Patinete elétrico";
    }

    @Override
    public double getUnlockingFee() {
        return UNLOCKING_FEE;
    }

    @Override
    public double getCostPerMinuteUsed() {
        return COST_PER_MINUTE_USED;
    }

    @Override
    public int getBatteryUsagePercentagePerMinute() {
        return BATTERY_USAGE_PERCENTAGE_PER_MINUTE;
    }

    /**
     * @return false, scooters always pay full price
     */
    @Override
    public boolean acceptsStudentDiscount() {
        return false;
    }
}
