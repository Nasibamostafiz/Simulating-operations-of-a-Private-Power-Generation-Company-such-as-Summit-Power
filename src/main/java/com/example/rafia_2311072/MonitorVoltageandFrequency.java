package com.example.rafia_2311072;

import java.io.Serializable;

public class MonitorVoltageandFrequency extends OperationsOfficer implements Serializable{
    private final int monitorID;
    private String substationUnit;
    private double voltageKV;
    private double frequencyHz;
    private String stabilityStatus;

    public MonitorVoltageandFrequency(int officerID, String name, String shift, int monitorID, String substationUnit, double voltageKV, double frequencyHz, String stabilityStatus) {
        super(officerID, name, shift);
        this.monitorID = monitorID;
        this.substationUnit = substationUnit;
        this.voltageKV = voltageKV;
        this.frequencyHz = frequencyHz;
        this.stabilityStatus = stabilityStatus;
    }

    public int getMonitorID() {
        return monitorID;
    }

    public String getSubstationUnit() {
        return substationUnit;
    }

    public double getVoltageKV() {
        return voltageKV;
    }

    public double getFrequencyHz() {
        return frequencyHz;
    }

    public String getStabilityStatus() {
        return stabilityStatus;
    }

    public void setSubstationUnit(String substationUnit) {
        this.substationUnit = substationUnit;
    }

    public void setVoltageKV(double voltageKV) {
        this.voltageKV = voltageKV;
    }

    public void setFrequencyHz(double frequencyHz) {
        this.frequencyHz = frequencyHz;
    }

    public void setStabilityStatus(String stabilityStatus) {
        this.stabilityStatus = stabilityStatus;
    }

    @Override
    public String toString() {
        return "MonitorVoltageandFrequency{" +
                "monitorID=" + monitorID +
                ", substationUnit='" + substationUnit + '\'' +
                ", voltageKV=" + voltageKV +
                ", frequencyHz=" + frequencyHz +
                ", stabilityStatus='" + stabilityStatus + '\'' +
                '}';
    }
}
