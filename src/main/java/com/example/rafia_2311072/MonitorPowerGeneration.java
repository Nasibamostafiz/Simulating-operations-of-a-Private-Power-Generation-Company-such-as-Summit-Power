package com.example.rafia_2311072;

import java.io.Serializable;

public class MonitorPowerGeneration extends OperationsOfficer implements Serializable{
    private final int generatorID;
    private String generatorName;
    private String energySource;
    private String operationalStatus;

    public MonitorPowerGeneration(int officerID, String name, String shift, int generatorID, String generatorName, String energySource, String operationalStatus) {
        super(officerID, name, shift);
        this.generatorID = generatorID;
        this.generatorName = generatorName;
        this.energySource = energySource;
        this.operationalStatus = operationalStatus;
    }

    public int getGeneratorID() {
        return generatorID;
    }

    public String getGeneratorName() {
        return generatorName;
    }

    public String getEnergySource() {
        return energySource;
    }

    public String getOperationalStatus() {
        return operationalStatus;
    }

    public void setGeneratorName(String generatorName) {
        this.generatorName = generatorName;
    }

    public void setEnergySource(String energySource) {
        this.energySource = energySource;
    }

    public void setOperationalStatus(String operationalStatus) {
        this.operationalStatus = operationalStatus;
    }

    @Override
    public String toString() {
        return "MonitorPowerGeneration{" +
                "generatorID=" + generatorID +
                ", generatorName='" + generatorName + '\'' +
                ", energySource='" + energySource + '\'' +
                ", operationalStatus='" + operationalStatus + '\'' +
                '}';
    }
}
