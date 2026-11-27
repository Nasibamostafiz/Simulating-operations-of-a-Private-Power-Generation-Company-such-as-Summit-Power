package com.example.finalproject.Nasiba_2311990;

import java.time.LocalDate;

public class FuelQualityLogging {

        private String batchId;
        private String poId;
        private String fuelType;
        private double calorificValue;
        private double sulfurContent;
        private String labResult;
        private LocalDate testDate;


    public FuelQualityLogging(String batchId, String poId, String fuelType, double calorificValue, double sulfurContent, String labResult, LocalDate testDate) {
        this.batchId = batchId;
        this.poId = poId;
        this.fuelType = fuelType;
        this.calorificValue = calorificValue;
        this.sulfurContent = sulfurContent;
        this.labResult = labResult;
        this.testDate = testDate;
    }

    public String getBatchId() {
        return batchId;
    }

    public String getPoId() {
        return poId;
    }

    public String getFuelType() {
        return fuelType;
    }

    public double getCalorificValue() {
        return calorificValue;
    }

    public double getSulfurContent() {
        return sulfurContent;
    }

    public String getLabResult() {
        return labResult;
    }

    public LocalDate getTestDate() {
        return testDate;
    }

    public void setBatchId(String batchId) {
        this.batchId = batchId;
    }

    public void setPoId(String poId) {
        this.poId = poId;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    public void setCalorificValue(double calorificValue) {
        this.calorificValue = calorificValue;
    }

    public void setSulfurContent(double sulfurContent) {
        this.sulfurContent = sulfurContent;
    }

    public void setLabResult(String labResult) {
        this.labResult = labResult;
    }

    public void setTestDate(LocalDate testDate) {
        this.testDate = testDate;
    }

    @Override
    public String toString() {
        return "FuelQualityLogging{" +
                "batchId='" + batchId + '\'' +
                ", poId='" + poId + '\'' +
                ", fuelType='" + fuelType + '\'' +
                ", calorificValue=" + calorificValue +
                ", sulfurContent=" + sulfurContent +
                ", labResult='" + labResult + '\'' +
                ", testDate=" + testDate +
                '}';
    }
}
