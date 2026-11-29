package com.gsdagustavo.model.vehicle;

/**
 * Electric bicycle. Uses 1% of battery per minute.
 */
public class ElectricBicycle extends ElectricVehicle {
    public static final double UNLOCKING_FEE = 2.0;
    public static final double COST_PER_MINUTE_USED = 0.30;
    public static final int BATTERY_USAGE_PERCENTAGE_PER_MINUTE = 1;

    /**
     * @param code              the vehicle code
     * @param model             the vehicle model
     * @param batteryPercentage the starting battery, from 0 to 100
     */
    public ElectricBicycle(String code, String model, int batteryPercentage) {
        super(code, model, batteryPercentage);
    }

    @Override
    public String getTypeName() {
        return "Bicicleta elétrica";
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
}
