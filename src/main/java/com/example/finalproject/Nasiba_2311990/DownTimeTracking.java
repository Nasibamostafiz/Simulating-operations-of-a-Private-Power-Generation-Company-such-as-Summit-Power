package com.example.finalproject.Nasiba_2311990;

import java.time.LocalDate;

public class DownTimeTracking {

    private String downtimeId ;
    private String unitId ;
    private String reason ;
    private double durationHours ;
    private LocalDate date ;

    public String getDowntimeId() {
        return downtimeId;
    }

    public String getUnitId() {
        return unitId;
    }

    public String getReason() {
        return reason;
    }

    public double getDurationHours() {
        return durationHours;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDowntimeId(String downtimeId) {
        this.downtimeId = downtimeId;
    }

    public void setUnitId(String unitId) {
        this.unitId = unitId;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public void setDurationHours(double durationHours) {
        this.durationHours = durationHours;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    @Override
    public String toString() {
        return "DownTimeTracking{" +
                "downtimeId='" + downtimeId + '\'' +
                ", unitId='" + unitId + '\'' +
                ", reason='" + reason + '\'' +
                ", durationHours=" + durationHours +
                ", date=" + date +
                '}';
    }

    public DownTimeTracking(String downtimeId, String unitId, String reason, double durationHours, LocalDate date) {
        this.downtimeId = downtimeId;
        this.unitId = unitId;
        this.reason = reason;
        this.durationHours = durationHours;
        this.date = date;





    }
}
