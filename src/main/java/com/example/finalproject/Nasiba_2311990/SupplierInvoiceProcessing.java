package com.example.finalproject.Nasiba_2311990;

import java.time.LocalDate;

public class SupplierInvoiceProcessing {
    private String invoiceId ;
    private String poId ;
    private String supplierName ;
    private double totalAmount ;
    private LocalDate invoiceDate ;
    private String PaymentStatus ;

    public String getInvoiceId() {
        return invoiceId;
    }

    public String getPoId() {
        return poId;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public LocalDate getInvoiceDate() {
        return invoiceDate;
    }

    public String getPaymentStatus() {
        return PaymentStatus;
    }

    public void setInvoiceId(String invoiceId) {
        this.invoiceId = invoiceId;
    }

    public void setPoId(String poId) {
        this.poId = poId;
    }

    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public void setInvoiceDate(LocalDate invoiceDate) {
        this.invoiceDate = invoiceDate;
    }

    public void setPaymentStatus(String paymentStatus) {
        PaymentStatus = paymentStatus;
    }

    @Override
    public String toString() {
        return "SupplierInvoiceProcessing{" +
                "invoiceId='" + invoiceId + '\'' +
                ", poId='" + poId + '\'' +
                ", supplierName='" + supplierName + '\'' +
                ", totalAmount=" + totalAmount +
                ", invoiceDate=" + invoiceDate +
                ", PaymentStatus='" + PaymentStatus + '\'' +
                '}';
    }

    public SupplierInvoiceProcessing(String invoiceId, String poId, String supplierName, double totalAmount, LocalDate invoiceDate, String paymentStatus) {
        this.invoiceId = invoiceId;
        this.poId = poId;
        this.supplierName = supplierName;
        this.totalAmount = totalAmount;
        this.invoiceDate = invoiceDate;
        PaymentStatus = paymentStatus;



    }
}
