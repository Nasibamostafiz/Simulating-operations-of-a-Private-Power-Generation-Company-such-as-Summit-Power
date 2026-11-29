package com.example.rafia_2311072;

import java.io.Serializable;

public class improvePlantEfficiencyandProductivity extends  PlantManager implements Serializable{
    private final int initiativeID;
    private String processName;
    private double currentOutputRate;
    private double targetOutputRate;
    private String status;

    public improvePlantEfficiencyandProductivity(int managerID, String name, String department, int initiativeID, String processName, double currentOutputRate, double targetOutputRate, String status) {
        super(managerID, name, department);
        this.initiativeID = initiativeID;
        this.processName = processName;
        this.currentOutputRate = currentOutputRate;
        this.targetOutputRate = targetOutputRate;
        this.status = status;
    }

    public int getInitiativeID() {
        return initiativeID;
    }

    public String getProcessName() {
        return processName;
    }

    public double getCurrentOutputRate() {
        return currentOutputRate;
    }

    public double getTargetOutputRate() {
        return targetOutputRate;
    }

    public String getStatus() {
        return status;
    }

    public void setProcessName(String processName) {
        this.processName = processName;
    }

    public void setCurrentOutputRate(double currentOutputRate) {
        this.currentOutputRate = currentOutputRate;
    }

    public void setTargetOutputRate(double targetOutputRate) {
        this.targetOutputRate = targetOutputRate;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "ImprovePlantEfficiencyProductivity{" +
                "initiativeID=" + initiativeID +
                ", processName='" + processName + '\'' +
                ", currentOutputRate=" + currentOutputRate +
                ", targetOutputRate=" + targetOutputRate +
                ", status='" + status + '\'' +
                '}';
    }
}
