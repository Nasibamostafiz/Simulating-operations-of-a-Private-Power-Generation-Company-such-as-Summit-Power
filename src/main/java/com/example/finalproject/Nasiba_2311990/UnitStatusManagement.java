package com.example.finalproject.Nasiba_2311990;

public class UnitStatusManagement {
    private String unitId ;
    private String unitName ;
    private double capacityMW ;
    private String currentStatus ;
    private String updatedBy ;

    public String getUnitId() {
        return unitId;
    }

    public String getUnitName() {
        return unitName;
    }

    public double getCapacityMW() {
        return capacityMW;
    }

    public String getCurrentStatus() {
        return currentStatus;
    }

    public String getUpdatedBy() {
        return updatedBy;
    }

    public void setUnitId(String unitId) {
        this.unitId = unitId;
    }

    public void setUnitName(String unitName) {
        this.unitName = unitName;
    }

    public void setCapacityMW(double capacityMW) {
        this.capacityMW = capacityMW;
    }

    public void setCurrentStatus(String currentStatus) {
        this.currentStatus = currentStatus;
    }

    public void setUpdatedBy(String updatedBy) {
        this.updatedBy = updatedBy;
    }

    @Override
    public String toString() {
        return "UnitStatusManagement{" +
                "unitId='" + unitId + '\'' +
                ", unitName='" + unitName + '\'' +
                ", capacityMW=" + capacityMW +
                ", currentStatus='" + currentStatus + '\'' +
                ", updatedBy='" + updatedBy + '\'' +
                '}';
    }

    public UnitStatusManagement(String unitId, String unitName, double capacityMW, String currentStatus, String updatedBy) {
        this.unitId = unitId;
        this.unitName = unitName;
        this.capacityMW = capacityMW;
        this.currentStatus = currentStatus;
        this.updatedBy = updatedBy;



    }
}
