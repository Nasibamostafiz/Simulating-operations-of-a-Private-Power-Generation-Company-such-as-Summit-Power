package com.example.rafia_2311072;

import java.io.Serializable;

public class EnsureSafePlantOperation extends OperationsOfficer implements Serializable{
    private final int safetyID;
    private String plantZone;
    private String hazardType;
    private String riskLevel;
    private String complianceStatus;

    public EnsureSafePlantOperation(int officerID, String name, String shift, int safetyID, String plantZone, String hazardType, String riskLevel, String complianceStatus) {
        super(officerID, name, shift);
        this.safetyID = safetyID;
        this.plantZone = plantZone;
        this.hazardType = hazardType;
        this.riskLevel = riskLevel;
        this.complianceStatus = complianceStatus;
    }

    public int getSafetyID() {
        return safetyID;
    }

    public String getPlantZone() {
        return plantZone;
    }

    public String getHazardType() {
        return hazardType;
    }

    public String getRiskLevel() {
        return riskLevel;
    }

    public String getComplianceStatus() {
        return complianceStatus;
    }

    public void setPlantZone(String plantZone) {
        this.plantZone = plantZone;
    }

    public void setHazardType(String hazardType) {
        this.hazardType = hazardType;
    }

    public void setRiskLevel(String riskLevel) {
        this.riskLevel = riskLevel;
    }

    public void setComplianceStatus(String complianceStatus) {
        this.complianceStatus = complianceStatus;
    }

    @Override
    public String toString() {
        return "EnsureSafePlantOperation{" +
                "safetyID=" + safetyID +
                ", plantZone='" + plantZone + '\'' +
                ", hazardType='" + hazardType + '\'' +
                ", riskLevel='" + riskLevel + '\'' +
                ", complianceStatus='" + complianceStatus + '\'' +
                '}';
    }

}
