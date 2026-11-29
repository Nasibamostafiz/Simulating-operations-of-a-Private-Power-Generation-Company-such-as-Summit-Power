package com.example.rafia_2311072;

import java.io.Serializable;

public class Manageplantoperations extends  PlantManager implements Serializable{
    private final int plantID;
    private String plantSection;
    private String supervisorName;
    private int targetOutput;
    private int actualOutput;
    private String operationStatus;

    public Manageplantoperations(int managerID, String name, String department, int plantID, String plantSection, String supervisorName, int targetOutput, int actualOutput, String operationStatus) {
        super(managerID, name, department);
        this.plantID = plantID;
        this.plantSection = plantSection;
        this.supervisorName = supervisorName;
        this.targetOutput = targetOutput;
        this.actualOutput = actualOutput;
        this.operationStatus = operationStatus;
    }

    public int getPlantID() {
        return plantID;
    }

    public String getPlantSection() {
        return plantSection;
    }

    public String getSupervisorName() {
        return supervisorName;
    }

    public int getTargetOutput() {
        return targetOutput;
    }

    public int getActualOutput() {
        return actualOutput;
    }

    public String getOperationStatus() {
        return operationStatus;
    }

    public void setPlantSection(String plantSection) {
        this.plantSection = plantSection;
    }

    public void setSupervisorName(String supervisorName) {
        this.supervisorName = supervisorName;
    }

    public void setTargetOutput(int targetOutput) {
        this.targetOutput = targetOutput;
    }

    public void setActualOutput(int actualOutput) {
        this.actualOutput = actualOutput;
    }

    public void setOperationStatus(String operationStatus) {
        this.operationStatus = operationStatus;
    }

    @Override
    public String toString() {
        return "Manageplantoperations{" +
                "plantID=" + plantID +
                ", plantSection='" + plantSection + '\'' +
                ", supervisorName='" + supervisorName + '\'' +
                ", targetOutput=" + targetOutput +
                ", actualOutput=" + actualOutput +
                ", operationStatus='" + operationStatus + '\'' +
                '}';
    }
}
