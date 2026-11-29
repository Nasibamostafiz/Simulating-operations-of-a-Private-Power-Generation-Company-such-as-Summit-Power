package com.example.finalproject.Nasiba_2311990;

import java.time.LocalDate;

public class DelivaryValidation {

    private String deliveryId ;
    private String poId ; //purchase order id
    private double orderedQty ;
    private double receivedQty ;
    private LocalDate deliveryDate ;
    private String validationStatus ;

    public String getDeliveryId() {
        return deliveryId;
    }

    public String getPoId() {
        return poId;
    }

    public double getOrderedQty() {
        return orderedQty;
    }

    public double getReceivedQty() {
        return receivedQty;
    }

    public LocalDate getDeliveryDate() {
        return deliveryDate;
    }

    public String getValidationStatus() {
        return validationStatus;
    }

    public void setDeliveryId(String deliveryId) {
        this.deliveryId = deliveryId;
    }

    public void setPoId(String poId) {
        this.poId = poId;
    }

    public void setOrderedQty(double orderedQty) {
        this.orderedQty = orderedQty;
    }

    public void setReceivedQty(double receivedQty) {
        this.receivedQty = receivedQty;
    }

    public void setDeliveryDate(LocalDate deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public void setValidationStatus(String validationStatus) {
        this.validationStatus = validationStatus;
    }

    @Override
    public String toString() {
        return "DelivaryValidation{" +
                "deliveryId='" + deliveryId + '\'' +
                ", poId='" + poId + '\'' +
                ", orderedQty=" + orderedQty +
                ", receivedQty=" + receivedQty +
                ", deliveryDate=" + deliveryDate +
                ", validationStatus='" + validationStatus + '\'' +
                '}';
    }

    public DelivaryValidation(String deliveryId, String poId, double orderedQty, double receivedQty, LocalDate deliveryDate, String validationStatus) {
        this.deliveryId = deliveryId;
        this.poId = poId;
        this.orderedQty = orderedQty;
        this.receivedQty = receivedQty;
        this.deliveryDate = deliveryDate;
        this.validationStatus = validationStatus;



    }
}
