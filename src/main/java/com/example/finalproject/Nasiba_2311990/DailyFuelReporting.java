package com.example.finalproject.Nasiba_2311990;

import java.time.LocalDate;

public class DailyFuelReporting {

    private String reportId ;
    private LocalDate reportDate ;
    private String fuelType ;
    private double totalConsumed ;
    private double closingStock ;
    private String remark ;

    public String getReportId() {
        return reportId;
    }

    public LocalDate getReportDate() {
        return reportDate;
    }

    public String getFuelType() {
        return fuelType;
    }

    public double getTotalConsumed() {
        return totalConsumed;
    }

    public double getClosingStock() {
        return closingStock;
    }

    public String getRemark() {
        return remark;
    }

    public void setReportId(String reportId) {
        this.reportId = reportId;
    }

    public void setReportDate(LocalDate reportDate) {
        this.reportDate = reportDate;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    public void setTotalConsumed(double totalConsumed) {
        this.totalConsumed = totalConsumed;
    }

    public void setClosingStock(double closingStock) {
        this.closingStock = closingStock;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    @Override
    public String toString() {
        return "DailyFuelReporting{" +
                "reportId='" + reportId + '\'' +
                ", reportDate=" + reportDate +
                ", fuelType='" + fuelType + '\'' +
                ", totalConsumed=" + totalConsumed +
                ", closingStock=" + closingStock +
                ", remark='" + remark + '\'' +
                '}';
    }

    public DailyFuelReporting(String reportId, LocalDate reportDate, String fuelType, double totalConsumed, double closingStock, String remark) {
        this.reportId = reportId;
        this.reportDate = reportDate;
        this.fuelType = fuelType;
        this.totalConsumed = totalConsumed;
        this.closingStock = closingStock;
        this.remark = remark;



    }
}
