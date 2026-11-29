package com.example.rafia_2311072;

import java.time.LocalDate;

import java.io.Serializable;

public class EnsureSafetyandCompliance extends  PlantManager implements Serializable{
    private final int complianceID;
    private String regulationStandard;
    private String department;
    private String complianceStatus;
    private LocalDate expiryDate;

    public EnsureSafetyandCompliance(int managerID, String name, String department, int complianceID, String regulationStandard, String department1, String complianceStatus, LocalDate expiryDate) {
        super(managerID, name, department);
        this.complianceID = complianceID;
        this.regulationStandard = regulationStandard;
        this.department = department1;
        this.complianceStatus = complianceStatus;
        this.expiryDate = expiryDate;
    }

    public int getComplianceID() {
        return complianceID;
    }

    public String getRegulationStandard() {
        return regulationStandard;
    }

    public String getDepartment() {
        return department;
    }

    public String getComplianceStatus() {
        return complianceStatus;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setRegulationStandard(String regulationStandard) {
        this.regulationStandard = regulationStandard;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setComplianceStatus(String complianceStatus) {
        this.complianceStatus = complianceStatus;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    @Override
    public String toString() {
        return "EnsureSafetyandCompliance{" +
                "complianceID=" + complianceID +
                ", regulationStandard='" + regulationStandard + '\'' +
                ", department='" + department + '\'' +
                ", complianceStatus='" + complianceStatus + '\'' +
                ", expiryDate=" + expiryDate +
                '}';
    }

}
