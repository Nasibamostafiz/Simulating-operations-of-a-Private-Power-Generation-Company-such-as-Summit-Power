package com.example.rafia_2311072;

import java.io.Serializable;

public class Ensuresmoothdailyadministration extends  PlantManager implements Serializable {
    private final int adminTaskID;
    private String department;
    private String taskTitle;
    private String status;

    public Ensuresmoothdailyadministration(int managerID, String name, String department, int adminTaskID, String department1, String taskTitle, String status) {
        super(managerID, name, department);
        this.adminTaskID = adminTaskID;
        this.department = department1;
        this.taskTitle = taskTitle;
        this.status = status;
    }

    public int getAdminTaskID() {
        return adminTaskID;
    }

    public String getDepartment() {
        return department;
    }

    public String getTaskTitle() {
        return taskTitle;
    }

    public String getStatus() {
        return status;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setTaskTitle(String taskTitle) {
        this.taskTitle = taskTitle;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Ensuresmoothdailyadministration{" +
                "adminTaskID=" + adminTaskID +
                ", department='" + department + '\'' +
                ", taskTitle='" + taskTitle + '\'' +
                ", status='" + status + '\'' +
                '}';
    }

}
