package com.gsdagustavo.model.report;

import com.gsdagustavo.model.util.MoneyUtils;

/**
 * A line of the revenue report, with the totals of one vehicle type.
 */
public class BillingReportLine {
    private final String vehicleTypeName;
    private int travelCount;
    private double totalAmount;

    /**
     * @param vehicleTypeName the vehicle type name
     */
    public BillingReportLine(String vehicleTypeName) {
        this.vehicleTypeName = vehicleTypeName;
        this.travelCount = 0;
        this.totalAmount = 0;
    }

    /**
     * Adds one trip and its price to the line.
     *
     * @param price the trip price
     */
    public void addTravel(double price) {
        this.travelCount++;
        this.totalAmount = MoneyUtils.round(totalAmount + price);
    }

    /**
     * @return the vehicle type name
     */
    public String getVehicleTypeName() {
        return vehicleTypeName;
    }

    /**
     * @return the number of trips
     */
    public int getTravelCount() {
        return travelCount;
    }

    /**
     * @return the amount earned
     */
    public double getTotalAmount() {
        return totalAmount;
    }
}
