package com.example.rafia_2311072;

import java.io.Serializable;

public class MaintainStableOperation extends OperationsOfficer implements Serializable {
    private final int operationID;
    private String plantUnit;
    private String operationalStatus;
    private String preventiveAction;

    public MaintainStableOperation(int officerID, String name, String shift, int operationID, String plantUnit, String operationalStatus, String preventiveAction) {
        super(officerID, name, shift);
        this.operationID = operationID;
        this.plantUnit = plantUnit;
        this.operationalStatus = operationalStatus;
        this.preventiveAction = preventiveAction;
    }

    public int getOperationID() {
        return operationID;
    }

    public String getPlantUnit() {
        return plantUnit;
    }

    public String getOperationalStatus() {
        return operationalStatus;
    }

    public String getPreventiveAction() {
        return preventiveAction;
    }

    public void setPlantUnit(String plantUnit) {
        this.plantUnit = plantUnit;
    }

    public void setOperationalStatus(String operationalStatus) {
        this.operationalStatus = operationalStatus;
    }

    public void setPreventiveAction(String preventiveAction) {
        this.preventiveAction = preventiveAction;
    }

    @Override
    public String toString() {
        return "MaintainStableOperation{" +
                "operationID=" + operationID +
                ", plantUnit='" + plantUnit + '\'' +
                ", operationalStatus='" + operationalStatus + '\'' +
                ", preventiveAction='" + preventiveAction + '\'' +
                '}';
    }
}
