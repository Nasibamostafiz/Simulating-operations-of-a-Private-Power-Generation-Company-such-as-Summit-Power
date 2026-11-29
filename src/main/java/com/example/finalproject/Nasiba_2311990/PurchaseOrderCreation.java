package com.example.finalproject.Nasiba_2311990;

import java.time.LocalDate;

public class PurchaseOrderCreation {

    private String poID ;
    private String SupplierName ;
    private String fuelType ;
    private double orderedQty ;
    private double recievedQty ;
    private double unitPrice ;
    private LocalDate orderData ;
    private String status ;

    public String getPoID() {
        return poID;
    }

    public String getSupplierName() {
        return SupplierName;
    }

    public String getFuelType() {
        return fuelType;
    }

    public double getOrderedQty() {
        return orderedQty;
    }

    public double getRecievedQty() {
        return recievedQty;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public LocalDate getOrderData() {
        return orderData;
    }

    public String getStatus() {
        return status;
    }

    public void setPoID(String poID) {
        this.poID = poID;
    }

    public void setSupplierName(String supplierName) {
        SupplierName = supplierName;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    public void setOrderedQty(double orderedQty) {
        this.orderedQty = orderedQty;
    }

    public void setRecievedQty(double recievedQty) {
        this.recievedQty = recievedQty;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public void setOrderData(LocalDate orderData) {
        this.orderData = orderData;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "PurchaseOrderCreation{" +
                "poID='" + poID + '\'' +
                ", SupplierName='" + SupplierName + '\'' +
                ", fuelType='" + fuelType + '\'' +
                ", orderedQty=" + orderedQty +
                ", recievedQty=" + recievedQty +
                ", unitPrice=" + unitPrice +
                ", orderData=" + orderData +
                ", status='" + status + '\'' +
                '}';
    }

    public PurchaseOrderCreation(String poID, String supplierName, String fuelType, double orderedQty, double recievedQty, double unitPrice, LocalDate orderData, String status) {
        this.poID = poID;
        SupplierName = supplierName;
        this.fuelType = fuelType;
        this.orderedQty = orderedQty;
        this.recievedQty = recievedQty;
        this.unitPrice = unitPrice;
        this.orderData = orderData;
        this.status = status;






    }

}
