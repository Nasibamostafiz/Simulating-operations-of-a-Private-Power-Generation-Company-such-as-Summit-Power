package com.example.finalproject.Nasiba_2311990;

public class RealTimeStockMonitoring {

    private String tankId ;
    private String fuelType ;
    private double currentStock ;
    private double capacity ;
    private String unit ;

    public String getTankId() {
        return tankId;
    }

    public String getFuelType() {
        return fuelType;
    }

    public double getCurrentStock() {
        return currentStock;
    }

    public double getCapacity() {
        return capacity;
    }

    public String getUnit() {
        return unit;
    }

    public void setTankId(String tankId) {
        this.tankId = tankId;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    public void setCurrentStock(double currentStock) {
        this.currentStock = currentStock;
    }

    public void setCapacity(double capacity) {
        this.capacity = capacity;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    @Override
    public String toString() {
        return "RealTimeStockMonitoring{" +
                "tankId='" + tankId + '\'' +
                ", fuelType='" + fuelType + '\'' +
                ", currentStock=" + currentStock +
                ", capacity=" + capacity +
                ", unit='" + unit + '\'' +
                '}';
    }

    public RealTimeStockMonitoring(String tankId, String fuelType, double currentStock, double capacity, String unit) {
        this.tankId = tankId;
        this.fuelType = fuelType;
        this.currentStock = currentStock;
        this.capacity = capacity;
        this.unit = unit;



    }
}
