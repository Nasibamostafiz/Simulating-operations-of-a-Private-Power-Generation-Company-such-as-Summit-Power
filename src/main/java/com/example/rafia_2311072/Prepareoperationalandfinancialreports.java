package com.example.rafia_2311072;

import java.io.Serializable;

public class Prepareoperationalandfinancialreports extends  PlantManager implements Serializable{
    private final int reportID;
    private String reportTitle;
    private String reportType;
    private double totalRevenue;
    private double operationalExpenses;
    private String approvalStatus;

    public Prepareoperationalandfinancialreports(int managerID, String name, String department, int reportID, String reportTitle, String reportType, double totalRevenue, double operationalExpenses, String approvalStatus) {
        super(managerID, name, department);
        this.reportID = reportID;
        this.reportTitle = reportTitle;
        this.reportType = reportType;
        this.totalRevenue = totalRevenue;
        this.operationalExpenses = operationalExpenses;
        this.approvalStatus = approvalStatus;
    }

    public int getReportID() {
        return reportID;
    }

    public String getReportTitle() {
        return reportTitle;
    }

    public String getReportType() {
        return reportType;
    }

    public double getTotalRevenue() {
        return totalRevenue;
    }

    public double getOperationalExpenses() {
        return operationalExpenses;
    }

    public String getApprovalStatus() {
        return approvalStatus;
    }

    public void setReportTitle(String reportTitle) {
        this.reportTitle = reportTitle;
    }

    public void setReportType(String reportType) {
        this.reportType = reportType;
    }

    public void setTotalRevenue(double totalRevenue) {
        this.totalRevenue = totalRevenue;
    }

    public void setOperationalExpenses(double operationalExpenses) {
        this.operationalExpenses = operationalExpenses;
    }

    public void setApprovalStatus(String approvalStatus) {
        this.approvalStatus = approvalStatus;
    }

    @Override
    public String toString() {
        return "Prepareoperationalandfinancialreports{" +
                "reportID=" + reportID +
                ", reportTitle='" + reportTitle + '\'' +
                ", reportType='" + reportType + '\'' +
                ", totalRevenue=" + totalRevenue +
                ", operationalExpenses=" + operationalExpenses +
                ", approvalStatus='" + approvalStatus + '\'' +
                '}';
    }
}
