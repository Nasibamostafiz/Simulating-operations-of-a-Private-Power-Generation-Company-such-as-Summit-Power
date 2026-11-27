package com.example.finalproject.Nasiba_2311990;

import java.time.LocalDate;

public class SparePartsRequisition {

    private String RequisitionID ;
    private String unitid ;
    private String partName ;
    private int quantity ;
    private String urgency ;
    private LocalDate requestDate ;

    public String getRequisitionID() {
        return RequisitionID;
    }

    public String getUnitid() {
        return unitid;
    }

    public String getPartName() {
        return partName;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getUrgency() {
        return urgency;
    }

    public LocalDate getRequestDate() {
        return requestDate;
    }

    public void setRequisitionID(String requisitionID) {
        RequisitionID = requisitionID;
    }

    public void setUnitid(String unitid) {
        this.unitid = unitid;
    }

    public void setPartName(String partName) {
        this.partName = partName;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setUrgency(String urgency) {
        this.urgency = urgency;
    }

    public void setRequestDate(LocalDate requestDate) {
        this.requestDate = requestDate;
    }

    @Override
    public String toString() {
        return "SparePartsRequisition{" +
                "RequisitionID='" + RequisitionID + '\'' +
                ", unitid='" + unitid + '\'' +
                ", partName='" + partName + '\'' +
                ", quantity=" + quantity +
                ", urgency='" + urgency + '\'' +
                ", requestDate=" + requestDate +
                '}';
    }

    public SparePartsRequisition(String requisitionID, String unitid, String partName, int quantity, String urgency, LocalDate requestDate) {
        RequisitionID = requisitionID;
        this.unitid = unitid;
        this.partName = partName;
        this.quantity = quantity;
        this.urgency = urgency;
        this.requestDate = requestDate;




    }
}
