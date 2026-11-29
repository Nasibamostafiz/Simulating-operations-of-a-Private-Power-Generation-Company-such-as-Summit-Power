package com.example.rafia_2311072;

import java.io.Serializable;

public class Monitoremployeeperformance extends  PlantManager implements Serializable{
    private final int employeeID;
    private String employeeName;
    private String department;
    private double performanceScore;
    private String performanceRating;

    public Monitoremployeeperformance(int managerID, String name, String department, int employeeID, String employeeName, String department1, double performanceScore, String performanceRating) {
        super(managerID, name, department);
        this.employeeID = employeeID;
        this.employeeName = employeeName;
        this.department = department1;
        this.performanceScore = performanceScore;
        this.performanceRating = performanceRating;
    }

    public int getEmployeeID() {
        return employeeID;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getDepartment() {
        return department;
    }

    public double getPerformanceScore() {
        return performanceScore;
    }

    public String getPerformanceRating() {
        return performanceRating;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setPerformanceScore(double performanceScore) {
        this.performanceScore = performanceScore;
    }

    public void setPerformanceRating(String performanceRating) {
        this.performanceRating = performanceRating;
    }

    @Override
    public String toString() {
        return "Monitoremployeeperformance{" +
                "employeeID=" + employeeID +
                ", employeeName='" + employeeName + '\'' +
                ", department='" + department + '\'' +
                ", performanceScore=" + performanceScore +
                ", performanceRating='" + performanceRating + '\'' +
                '}';
    }
}
