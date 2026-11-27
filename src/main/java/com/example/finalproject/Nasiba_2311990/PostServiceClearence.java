package com.example.finalproject.Nasiba_2311990;

import java.time.LocalDate;

public class PostServiceClearence {

    private String clearanceId ;
    private String unitId ;
    private String engineerName ;
    private String safetyCheckStatus ;
    private LocalDate clearanceDate ;

    public String getClearanceId() {
        return clearanceId;
    }

    public String getEngineerName() {
        return engineerName;
    }

    public String getUnitId() {
        return unitId;
    }

    public String getSafetyCheckStatus() {
        return safetyCheckStatus;
    }

    public LocalDate getClearanceDate() {
        return clearanceDate;
    }

    public void setClearanceId(String clearanceId) {
        this.clearanceId = clearanceId;
    }

    public void setUnitId(String unitId) {
        this.unitId = unitId;
    }

    public void setEngineerName(String engineerName) {
        this.engineerName = engineerName;
    }

    public void setSafetyCheckStatus(String safetyCheckStatus) {
        this.safetyCheckStatus = safetyCheckStatus;
    }

    public void setClearanceDate(LocalDate clearanceDate) {
        this.clearanceDate = clearanceDate;
    }

    @Override
    public String toString() {
        return "PostServiceClearence{" +
                "clearanceId='" + clearanceId + '\'' +
                ", unitId='" + unitId + '\'' +
                ", engineerName='" + engineerName + '\'' +
                ", safetyCheckStatus='" + safetyCheckStatus + '\'' +
                ", clearanceDate=" + clearanceDate +
                '}';
    }

    public PostServiceClearence(String clearanceId, String unitId, String engineerName, String safetyCheckStatus, LocalDate clearanceDate) {
        this.clearanceId = clearanceId;
        this.unitId = unitId;
        this.engineerName = engineerName;
        this.safetyCheckStatus = safetyCheckStatus;
        this.clearanceDate = clearanceDate;



    }
}
