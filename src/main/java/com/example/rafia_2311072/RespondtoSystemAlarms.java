package com.example.rafia_2311072;

import java.time.LocalDateTime;

import java.io.Serializable;

public class RespondtoSystemAlarms extends OperationsOfficer implements Serializable{
    private final int alarmID;
    private String alarmType;
    private String severity;
    private LocalDateTime alarmTime;

    public RespondtoSystemAlarms(int officerID, String name, String shift, int alarmID, String alarmType, String severity, LocalDateTime alarmTime) {
        super(officerID, name, shift);
        this.alarmID = alarmID;
        this.alarmType = alarmType;
        this.severity = severity;
        this.alarmTime = alarmTime;
    }

    public int getAlarmID() {
        return alarmID;
    }

    public String getAlarmType() {
        return alarmType;
    }

    public String getSeverity() {
        return severity;
    }

    public LocalDateTime getAlarmTime() {
        return alarmTime;
    }

    public void setAlarmType(String alarmType) {
        this.alarmType = alarmType;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }

    public void setAlarmTime(LocalDateTime alarmTime) {
        this.alarmTime = alarmTime;
    }

    @Override
    public String toString() {
        return "RespondtoSystemAlarms{" +
                "alarmID=" + alarmID +
                ", alarmType='" + alarmType + '\'' +
                ", severity='" + severity + '\'' +
                ", alarmTime=" + alarmTime +
                '}';
    }
}
