package com.example.rafia_2311072;

import java.io.Serializable;

public class CoordinateFieldOperators extends OperationsOfficer implements Serializable{
    private final int coordinationID;
    private String operatorName;
    private  String taskDescription;
    private  String status;

    public CoordinateFieldOperators(int officerID, String name, String shift, int coordinationID, String operatorName, String taskDescription, String status) {
        super(officerID, name, shift);
        this.coordinationID = coordinationID;
        this.operatorName = operatorName;
        this.taskDescription = taskDescription;
        this.status = status;
    }

    public int getCoordinationID() {
        return coordinationID;
    }

    public String getOperatorName() {
        return operatorName;
    }

    public String getTaskDescription() {
        return taskDescription;
    }

    public String getStatus() {
        return status;
    }

    public void setOperatorName(String operatorName) {
        this.operatorName = operatorName;
    }

    public void setTaskDescription(String taskDescription) {
        this.taskDescription = taskDescription;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "CoordinateFieldOperators{" +
                "coordinationID=" + coordinationID +
                ", operatorName='" + operatorName + '\'' +
                ", taskDescription='" + taskDescription + '\'' +
                ", status='" + status + '\'' +
                '}';
    }

}
