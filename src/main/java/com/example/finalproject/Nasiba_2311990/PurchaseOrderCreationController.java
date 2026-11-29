package com.example.finalproject.Nasiba_2311990;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class PurchaseOrderCreationController
{
    @javafx.fxml.FXML
    private TableColumn < PurchaseOrderCreation , String > StatusTV;
    @javafx.fxml.FXML
    private TextField UnitpriceTF;
    @javafx.fxml.FXML
    private TableColumn  < PurchaseOrderCreation , String > PoTV;
    @javafx.fxml.FXML
    private ComboBox  < String > FuelTypeCB;
    @javafx.fxml.FXML
    private TextField RecievedTF;
    @javafx.fxml.FXML
    private TableColumn  < PurchaseOrderCreation , String > OrderedTV;
    @javafx.fxml.FXML
    private TextField PoIdTF;
    @javafx.fxml.FXML
    private TableColumn  < PurchaseOrderCreation , Integer > UnitPriceTV;
    @javafx.fxml.FXML
    private ComboBox  < String >  StatusTF;
    @javafx.fxml.FXML
    private TableColumn  < PurchaseOrderCreation , String > FuelTypeTV;
    @javafx.fxml.FXML
    private TableColumn  < PurchaseOrderCreation , String > OrderTV;
    @javafx.fxml.FXML
    private TextField SupplierNameTF;
    @javafx.fxml.FXML
    private TableColumn  < PurchaseOrderCreation , String > SupplierTV;
    @javafx.fxml.FXML
    private TableColumn < PurchaseOrderCreation , String > RecievedTV;
    @javafx.fxml.FXML
    private TextField OrderedTF;
    @javafx.fxml.FXML
    private DatePicker OrderDateDP;
    @javafx.fxml.FXML
    private TableView  < PurchaseOrderCreation > TableView;

    @javafx.fxml.FXML
    public void initialize() {

        // " disel " , " natural Oil " , " Gas "

        FuelTypeCB.getItems().addAll(" disel " , " natural Oil " , " Gas ");
        StatusTF.getItems().addAll("Pending", "Approved", "Delivered", "Cancelled");


        PoTV.setCellValueFactory ( new PropertyValueFactory<>( " PO ID :   "));
        SupplierTV.setCellValueFactory ( new PropertyValueFactory<>( " Supplier Name :    "));
        FuelTypeTV.setCellValueFactory ( new PropertyValueFactory<>( " Fuel Type :  "));
        OrderedTV.setCellValueFactory ( new PropertyValueFactory<>( " Ordered Qty :    "));
        RecievedTV.setCellValueFactory ( new PropertyValueFactory<>( " Recieved Qty :    "));
        UnitPriceTV.setCellValueFactory ( new PropertyValueFactory<>( " Unit Price :   "));
        OrderTV.setCellValueFactory ( new PropertyValueFactory<>( " Order Date :   "));
        StatusTV.setCellValueFactory ( new PropertyValueFactory<>( " Status :    "));



    }

    @javafx.fxml.FXML
    public void PurchaseOrderTableButtonOnAction(ActionEvent actionEvent) {
    }
}