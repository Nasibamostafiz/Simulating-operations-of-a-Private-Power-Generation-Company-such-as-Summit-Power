package com.example.finalproject.Nasiba_2311990;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class LowStockAlertManagementController
{
    @javafx.fxml.FXML
    private TableColumn < LowStockAlertManagement , String > StatusTV;
    @javafx.fxml.FXML
    private ComboBox < String > FilterOfStatusCB;
    @javafx.fxml.FXML
    private TableView TablrView;
    @javafx.fxml.FXML
    private ComboBox StatusCB;
    @javafx.fxml.FXML
    private TableColumn < LowStockAlertManagement , String > FuelTypeTV;
    @javafx.fxml.FXML
    private ComboBox < String > FuelTypeCB;
    @javafx.fxml.FXML
    private TextField AlertIdTf;
    @javafx.fxml.FXML
    private TableColumn < LowStockAlertManagement , String > AlertIdTV;
    @javafx.fxml.FXML
    private TextField FilterAlertIdTF;
    @javafx.fxml.FXML
    private TextField QuantityTF;
    @javafx.fxml.FXML
    private TableColumn < LowStockAlertManagement , String > QuantityTV;

    @javafx.fxml.FXML
    public void initialize() {

        // " disel " , " natural Oil " , " Gas "


        FuelTypeCB.getItems().addAll(" disel " , " natural Oil " , " Gas ");
        StatusCB.getItems().addAll("Low Stock", "Critical", "Resolved");
        FilterOfStatusCB.getItems().addAll("Low Stock", "Critical", "Resolved");





        AlertIdTV.setCellValueFactory ( new PropertyValueFactory<>( " Alert Id : "));
        QuantityTV.setCellValueFactory ( new PropertyValueFactory<>( " available Quantity :  "));
        FuelTypeTV.setCellValueFactory ( new PropertyValueFactory<>( " Fuel Type :  "));
        StatusTV.setCellValueFactory ( new PropertyValueFactory<>( " Status :  "));

    }

    @javafx.fxml.FXML
    public void LoadAndFilterButtonOnAction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void AddToTheTableButtonOnAction(ActionEvent actionEvent) {
    }
}