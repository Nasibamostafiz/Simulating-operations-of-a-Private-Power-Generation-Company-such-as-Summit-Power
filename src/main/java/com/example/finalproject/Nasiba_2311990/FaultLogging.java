package com.example.finalproject.Nasiba_2311990;

import java.time.LocalDate;

public class FaultLogging {

    private String faultId ;
    private String unitId ;
    private String description ;
    private String severity ;
    private LocalDate reportedDate ;
    private double downtimeHours ;
    private boolean cleared ;

    public String getFaultId() {
        return faultId;
    }

    public String getUnitId() {
        return unitId;
    }

    public String getDescription() {
        return description;
    }

    public String getSeverity() {
        return severity;
    }

    public LocalDate getReportedDate() {
        return reportedDate;
    }

    public double getDowntimeHours() {
        return downtimeHours;
    }

    public boolean isCleared() {
        return cleared;
    }

    public void setFaultId(String faultId) {
        this.faultId = faultId;
    }

    public void setUnitId(String unitId) {
        this.unitId = unitId;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }

    public void setReportedDate(LocalDate reportedDate) {
        this.reportedDate = reportedDate;
    }

    public void setDowntimeHours(double downtimeHours) {
        this.downtimeHours = downtimeHours;
    }

    public void setCleared(boolean cleared) {
        this.cleared = cleared;
    }

    @Override
    public String toString() {
        return "FaultLoging{" +
                "faultId='" + faultId + '\'' +
                ", unitId='" + unitId + '\'' +
                ", description='" + description + '\'' +
                ", severity='" + severity + '\'' +
                ", reportedDate=" + reportedDate +
                ", downtimeHours=" + downtimeHours +
                ", cleared=" + cleared +
                '}';
    }

    public FaultLogging(String faultId, String unitId, String description, String severity, LocalDate reportedDate, double downtimeHours, boolean cleared) {
        this.faultId = faultId;
        this.unitId = unitId;
        this.description = description;
        this.severity = severity;
        this.reportedDate = reportedDate;
        this.downtimeHours = downtimeHours;
        this.cleared = cleared;




    }
}
