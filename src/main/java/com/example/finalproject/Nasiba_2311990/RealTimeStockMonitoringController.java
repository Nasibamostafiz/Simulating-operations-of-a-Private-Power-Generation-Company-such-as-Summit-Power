package com.example.finalproject.Nasiba_2311990;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class RealTimeStockMonitoringController
{
    @javafx.fxml.FXML
    private TextField CurrentStocjTF;
    @javafx.fxml.FXML
    private TableColumn < RealTimeStockMonitoring , String > CurrentStockTV;
    @javafx.fxml.FXML
    private TableColumn < RealTimeStockMonitoring , String > FuelTypeTV;
    @javafx.fxml.FXML
    private ComboBox <  String > FuelTypeCB;
    @javafx.fxml.FXML
    private TextField CapacityTF;
    @javafx.fxml.FXML
    private TextField TankIdFT;
    @javafx.fxml.FXML
    private TableColumn < RealTimeStockMonitoring , Integer > CapacotyTV;
    @javafx.fxml.FXML
    private TextField UnitTF;
    @javafx.fxml.FXML
    private TableColumn < RealTimeStockMonitoring , Integer > TankIdTV;
    @javafx.fxml.FXML
    private TableColumn < RealTimeStockMonitoring , Integer > UnitTV;
    @javafx.fxml.FXML
    private TableView < RealTimeStockMonitoring  > TableView;

    @javafx.fxml.FXML
    public void initialize() {

        FuelTypeCB.getItems().addAll(" disel " , " natural Oil " , " Gas ");

        TankIdTV.setCellValueFactory ( new PropertyValueFactory<>( " Tank ID :  "));
        UnitTV.setCellValueFactory ( new PropertyValueFactory<>( " Unit :   "));
        CurrentStockTV.setCellValueFactory ( new PropertyValueFactory<>( "Current Stock :   "));
        CapacotyTV.setCellValueFactory ( new PropertyValueFactory<>( " Capacity :   "));
        FuelTypeTV.setCellValueFactory ( new PropertyValueFactory<>( " Fuel Type :    "));



    }

    @javafx.fxml.FXML
    public void AddToTheTableButtonOnAction(ActionEvent actionEvent) {
    }
}