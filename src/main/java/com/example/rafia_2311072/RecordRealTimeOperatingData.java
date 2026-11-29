package com.example.rafia_2311072;

import java.io.Serializable;

public class RecordRealTimeOperatingData extends OperationsOfficer implements Serializable{
    private final int logID;
    private String unitName;
    private String parameterName;
    private double recordedValue;
    private String unitOfMeasure;
    private String alertStatus;

    public RecordRealTimeOperatingData(int officerID, String name, String shift, int logID, String unitName, String parameterName, double recordedValue, String unitOfMeasure, String alertStatus) {
        super(officerID, name, shift);
        this.logID = logID;
        this.unitName = unitName;
        this.parameterName = parameterName;
        this.recordedValue = recordedValue;
        this.unitOfMeasure = unitOfMeasure;
        this.alertStatus = alertStatus;
    }

    public double getRecordedValue() {
        return recordedValue;
    }

    public String getUnitName() {
        return unitName;
    }

    public String getParameterName() {
        return parameterName;
    }

    public String getUnitOfMeasure() {
        return unitOfMeasure;
    }

    public String getAlertStatus() {
        return alertStatus;
    }

    public int getLogID() {
        return logID;
    }

    public void setUnitName(String unitName) {
        this.unitName = unitName;
    }

    public void setParameterName(String parameterName) {
        this.parameterName = parameterName;
    }

    public void setRecordedValue(double recordedValue) {
        this.recordedValue = recordedValue;
    }

    public void setUnitOfMeasure(String unitOfMeasure) {
        this.unitOfMeasure = unitOfMeasure;
    }

    public void setAlertStatus(String alertStatus) {
        this.alertStatus = alertStatus;
    }

    @Override
    public String toString() {
        return "RecordRealTimeOperatingData{" +
                "logID=" + logID +
                ", unitName='" + unitName + '\'' +
                ", parameterName='" + parameterName + '\'' +
                ", recordedValue=" + recordedValue +
                ", unitOfMeasure='" + unitOfMeasure + '\'' +
                ", alertStatus='" + alertStatus + '\'' +
                '}';
    }
}
