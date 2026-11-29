package com.example.rafia_2311072;

import java.io.Serializable;

public class ControlPlantEquipment extends OperationsOfficer implements Serializable{
    private final int equipmentID;
    private String equipmentName;
    private String category;
    private String status;
    private double maintenanceCost;

    public ControlPlantEquipment(int officerID, String name, String shift, int equipmentID, String equipmentName, String category, String status, double maintenanceCost) {
        super(officerID, name, shift);
        this.equipmentID = equipmentID;
        this.equipmentName = equipmentName;
        this.category = category;
        this.status = status;
        this.maintenanceCost = maintenanceCost;
    }

    public int getEquipmentID() {
        return equipmentID;
    }

    public String getEquipmentName() {
        return equipmentName;
    }

    public String getCategory() {
        return category;
    }

    public String getStatus() {
        return status;
    }

    public double getMaintenanceCost() {
        return maintenanceCost;
    }

    public void setEquipmentName(String equipmentName) {
        this.equipmentName = equipmentName;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setMaintenanceCost(double maintenanceCost) {
        this.maintenanceCost = maintenanceCost;
    }

    @Override
    public String toString() {
        return "ControlPlantEquipment{" +
                "equipmentID=" + equipmentID +
                ", equipmentName='" + equipmentName + '\'' +
                ", category='" + category + '\'' +
                ", status='" + status + '\'' +
                ", maintenanceCost=" + maintenanceCost +
                '}';
    }


}
