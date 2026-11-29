package com.example.rafia_2311072;

import java.time.LocalDate;

import java.io.Serializable;

public class CoordinateMaintenanceActivities extends  PlantManager implements Serializable {
    private final int maintenanceID;
    private String maintenanceType;
    private LocalDate maintenanceDate;
    private String status;

    public CoordinateMaintenanceActivities(int managerID, String name, String department, int maintenanceID, String maintenanceType, LocalDate maintenanceDate, String status) {
        super(managerID, name, department);
        this.maintenanceID = maintenanceID;
        this.maintenanceType = maintenanceType;
        this.maintenanceDate = maintenanceDate;
        this.status = status;
    }

    public int getMaintenanceID() {
        return maintenanceID;
    }

    public String getMaintenanceType() {
        return maintenanceType;
    }

    public LocalDate getMaintenanceDate() {
        return maintenanceDate;
    }

    public String getStatus() {
        return status;
    }

    public void setMaintenanceType(String maintenanceType) {
        this.maintenanceType = maintenanceType;
    }

    public void setMaintenanceDate(LocalDate maintenanceDate) {
        this.maintenanceDate = maintenanceDate;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "CoordinateMaintenanceActivities{" +
                "maintenanceID=" + maintenanceID +
                ", maintenanceType='" + maintenanceType + '\'' +
                ", maintenanceDate=" + maintenanceDate +
                ", status='" + status + '\'' +
                '}';
    }
}
