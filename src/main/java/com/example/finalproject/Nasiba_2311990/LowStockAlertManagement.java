package com.example.finalproject.Nasiba_2311990;

public class LowStockAlertManagement {

    private String alertId ;
    private String fuelType ;
    private double availableQty ;
    private String status ;

    public String getAlertId() {
        return alertId;
    }

    public String getFuelType() {
        return fuelType;
    }

    public double getAvailableQty() {
        return availableQty;
    }

    public String getStatus() {
        return status;
    }

    public void setAlertId(String alertId) {
        this.alertId = alertId;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    public void setAvailableQty(double availableQty) {
        this.availableQty = availableQty;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "LowStockAlertManagement{" +
                "alertId='" + alertId + '\'' +
                ", fuelType='" + fuelType + '\'' +
                ", availableQty=" + availableQty +
                ", status='" + status + '\'' +
                '}';
    }

    public LowStockAlertManagement(String alertId, String fuelType, double availableQty, String status) {
        this.alertId = alertId;
        this.fuelType = fuelType;
        this.availableQty = availableQty;
        this.status = status;



    }
}
