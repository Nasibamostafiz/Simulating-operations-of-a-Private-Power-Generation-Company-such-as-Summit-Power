package com.example.finalproject.Nasiba_2311990;

import java.time.LocalDate;

public class PreventiveMainteneceScheduling {

    private String schedule ;
    private String unitID ;
    private String tasktype ;
    private LocalDate scheduleDate ;
    private String assignedTechnician ;
    private String status ;

    public String getSchedule() {
        return schedule;
    }

    public String getUnitID() {
        return unitID;
    }

    public String getTasktype() {
        return tasktype;
    }

    public LocalDate getScheduleDate() {
        return scheduleDate;
    }

    public String getAssignedTechnician() {
        return assignedTechnician;
    }

    public String getStatus() {
        return status;
    }

    public void setSchedule(String schedule) {
        this.schedule = schedule;
    }

    public void setUnitID(String unitID) {
        this.unitID = unitID;
    }

    public void setTasktype(String tasktype) {
        this.tasktype = tasktype;
    }

    public void setScheduleDate(LocalDate scheduleDate) {
        this.scheduleDate = scheduleDate;
    }

    public void setAssignedTechnician(String assignedTechnician) {
        this.assignedTechnician = assignedTechnician;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "PreventiveMainteneceScheduling{" +
                "schedule='" + schedule + '\'' +
                ", unitID='" + unitID + '\'' +
                ", tasktype='" + tasktype + '\'' +
                ", scheduleDate=" + scheduleDate +
                ", assignedTechnician='" + assignedTechnician + '\'' +
                ", status='" + status + '\'' +
                '}';
    }

    public PreventiveMainteneceScheduling(String schedule, String unitID, String tasktype, LocalDate scheduleDate, String assignedTechnician, String status) {
        this.schedule = schedule;
        this.unitID = unitID;
        this.tasktype = tasktype;
        this.scheduleDate = scheduleDate;
        this.assignedTechnician = assignedTechnician;
        this.status = status;



    }
}
