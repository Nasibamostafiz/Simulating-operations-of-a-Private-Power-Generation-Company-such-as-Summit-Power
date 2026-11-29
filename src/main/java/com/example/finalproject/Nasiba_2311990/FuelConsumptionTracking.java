package com.example.finalproject.Nasiba_2311990;

import java.time.LocalDate;

public class FuelConsumptionTracking {

    private String logID ;
    private LocalDate date ;
    private String unitId ;
    private String fuelType ;
    private double quanlityUsed ;
    private String shift ;

    public String getLogID() {
        return logID;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getUnitId() {
        return unitId;
    }

    public String getFuelType() {
        return fuelType;
    }

    public double getQuanlityUsed() {
        return quanlityUsed;
    }

    public String getShift() {
        return shift;
    }

    public void setLogID(String logID) {
        this.logID = logID;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setUnitId(String unitId) {
        this.unitId = unitId;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    public void setQuanlityUsed(double quanlityUsed) {
        this.quanlityUsed = quanlityUsed;
    }

    public void setShift(String shift) {
        this.shift = shift;
    }

    @Override
    public String toString() {
        return "FuelConsumptionTracking{" +
                "logID='" + logID + '\'' +
                ", date=" + date +
                ", unitId='" + unitId + '\'' +
                ", fuelType='" + fuelType + '\'' +
                ", quanlityUsed=" + quanlityUsed +
                ", shift='" + shift + '\'' +
                '}';
    }

    public FuelConsumptionTracking(String logID, LocalDate date, String unitId, String fuelType, double quanlityUsed, String shift) {
        this.logID = logID;
        this.date = date;
        this.unitId = unitId;
        this.fuelType = fuelType;
        this.quanlityUsed = quanlityUsed;
        this.shift = shift;




    }
}
