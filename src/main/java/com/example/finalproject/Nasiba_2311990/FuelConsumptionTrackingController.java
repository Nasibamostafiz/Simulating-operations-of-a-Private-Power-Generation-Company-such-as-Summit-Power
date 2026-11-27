package com.example.finalproject.Nasiba_2311990;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class FuelConsumptionTrackingController
{
    @javafx.fxml.FXML
    private TextField LogIdTF;
    @javafx.fxml.FXML
    private TableColumn < FuelConsumptionTracking , Integer > UnitIdTV;
    @javafx.fxml.FXML
    private TableColumn < FuelConsumptionTracking , Integer > DateTV;
    @javafx.fxml.FXML
    private ComboBox < String > FuelTypeCB;
    @javafx.fxml.FXML
    private DatePicker DateDP;
    @javafx.fxml.FXML
    private TableColumn < FuelConsumptionTracking , String >QuantityUsedTV;
    @javafx.fxml.FXML
    private TableColumn < FuelConsumptionTracking , Integer > LogIdTV;
    @javafx.fxml.FXML
    private TableColumn < FuelConsumptionTracking , String > ShiftTV;
    @javafx.fxml.FXML
    private TextField UnitIdTF;
    @javafx.fxml.FXML
    private ComboBox < String > ShiftCB;
    @javafx.fxml.FXML
    private TableColumn < FuelConsumptionTracking , String > FuelTypeTV;
    @javafx.fxml.FXML
    private TextField QuantutyUsedTF;
    @javafx.fxml.FXML
    private TableView < FuelConsumptionTracking > TableView;

    @javafx.fxml.FXML
    public void initialize() {


        FuelTypeCB.getItems().addAll( " disel " , " natural Oil " , " Gas " );
        ShiftCB.getItems().addAll("Morning", "Evening", "Night");


        LogIdTV.setCellValueFactory ( new PropertyValueFactory<>( "Log ID :    "));
        DateTV.setCellValueFactory ( new PropertyValueFactory<>( " Date :   "));
        UnitIdTV.setCellValueFactory ( new PropertyValueFactory<>( " Unit ID :   "));
        FuelTypeTV.setCellValueFactory ( new PropertyValueFactory<>( " Fuel Type :  "));
        QuantityUsedTV.setCellValueFactory ( new PropertyValueFactory<>( " Quantity Used : "));
        ShiftTV.setCellValueFactory ( new PropertyValueFactory<>( " Shift :   "));






    }

    @javafx.fxml.FXML
    public void AddToTheTableButtonOnAction(ActionEvent actionEvent) {
    }
}