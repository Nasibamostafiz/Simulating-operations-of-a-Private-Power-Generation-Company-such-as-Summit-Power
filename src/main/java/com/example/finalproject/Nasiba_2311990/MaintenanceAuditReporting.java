package com.example.finalproject.Nasiba_2311990;

import java.time.LocalDate;

public class MaintenanceAuditReporting {

    private String auditId ;
    private String unitid ;
    private LocalDate auditDate ;
    private String complianceStatus ;
    private String auditorRemarks ;

    public String getAuditId() {
        return auditId;
    }

    public String getUnitid() {
        return unitid;
    }

    public LocalDate getAuditDate() {
        return auditDate;
    }

    public String getComplianceStatus() {
        return complianceStatus;
    }

    public String getAuditorRemarks() {
        return auditorRemarks;
    }

    public void setAuditId(String auditId) {
        this.auditId = auditId;
    }

    public void setUnitid(String unitid) {
        this.unitid = unitid;
    }

    public void setAuditDate(LocalDate auditDate) {
        this.auditDate = auditDate;
    }

    public void setComplianceStatus(String complianceStatus) {
        this.complianceStatus = complianceStatus;
    }

    public void setAuditorRemarks(String auditorRemarks) {
        this.auditorRemarks = auditorRemarks;
    }

    @Override
    public String toString() {
        return "MaintenanceAuditReporting{" +
                "auditId='" + auditId + '\'' +
                ", unitid='" + unitid + '\'' +
                ", auditDate=" + auditDate +
                ", complianceStatus='" + complianceStatus + '\'' +
                ", auditorRemarks='" + auditorRemarks + '\'' +
                '}';
    }

    public MaintenanceAuditReporting(LocalDate auditDate, String auditId, String unitid, String complianceStatus, String auditorRemarks) {
        this.auditDate = auditDate;
        this.auditId = auditId;
        this.unitid = unitid;
        this.complianceStatus = complianceStatus;
        this.auditorRemarks = auditorRemarks;



    }
}
