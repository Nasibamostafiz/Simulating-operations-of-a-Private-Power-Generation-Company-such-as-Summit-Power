package com.example.finalproject.Nasiba_2311990;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class SupplierInvoiceProcessingController
{
    @javafx.fxml.FXML
    private DatePicker InvoiceDateDP;
    @javafx.fxml.FXML
    private TableColumn < SupplierInvoiceProcessing , Integer > TotalAmountTV;
    @javafx.fxml.FXML
    private TableColumn < SupplierInvoiceProcessing , Integer > InvoiceIdTV;
    @javafx.fxml.FXML
    private TableColumn < SupplierInvoiceProcessing , String > SupplierIdTV;
    @javafx.fxml.FXML
    private TextField PoIdTF;
    @javafx.fxml.FXML
    private TableColumn < SupplierInvoiceProcessing , String > PaymentStatusTV;
    @javafx.fxml.FXML
    private TextField TotalAmountTF;
    @javafx.fxml.FXML
    private TextField InvoiceIdTF;
    @javafx.fxml.FXML
    private TextField SupplierIdTF;
    @javafx.fxml.FXML
    private TableColumn < SupplierInvoiceProcessing , Integer > InvoiceDateTV;
    @javafx.fxml.FXML
    private ComboBox < String > PaymentStatusCB;
    @javafx.fxml.FXML
    private TableColumn < SupplierInvoiceProcessing , Integer > PoIdTV;
    @javafx.fxml.FXML
    private TableView < SupplierInvoiceProcessing > TableView;

    @javafx.fxml.FXML
    public void initialize() {

        PaymentStatusCB.getItems().addAll(" paid " , " unpaid ");

        InvoiceIdTV.setCellValueFactory ( new PropertyValueFactory<>( " Invoice ID :    "));
        PoIdTV.setCellValueFactory ( new PropertyValueFactory<>( " Po ID :    "));
        SupplierIdTV.setCellValueFactory ( new PropertyValueFactory<>( " Supplier ID :    "));
        TotalAmountTV.setCellValueFactory ( new PropertyValueFactory<>( " Total Amount :  "));
        InvoiceDateTV.setCellValueFactory ( new PropertyValueFactory<>( " Invoice Date :  "));
        PaymentStatusTV.setCellValueFactory ( new PropertyValueFactory<>( " Payment Status :    "));





    }

    @javafx.fxml.FXML
    public void AddToTheTableButtonOnAction(ActionEvent actionEvent) {
    }
}