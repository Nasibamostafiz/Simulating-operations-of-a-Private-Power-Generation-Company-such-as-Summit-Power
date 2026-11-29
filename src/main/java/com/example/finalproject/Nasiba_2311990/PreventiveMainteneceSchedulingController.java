package com.example.finalproject.Nasiba_2311990;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class PreventiveMainteneceSchedulingController
{
    @javafx.fxml.FXML
    private TextField UnitIdTF;
    @javafx.fxml.FXML
    private TableColumn < PreventiveMainteneceScheduling , Integer > UnitIdTV;
    @javafx.fxml.FXML
    private TextField AssignedTechTF;
    @javafx.fxml.FXML
    private ComboBox  < String > TaskTypeCB;
    @javafx.fxml.FXML
    private TableColumn  < PreventiveMainteneceScheduling , String > AssignTechTV;
    @javafx.fxml.FXML
    private TableColumn  < PreventiveMainteneceScheduling , Integer > ScheduledDateTV;
    @javafx.fxml.FXML
    private DatePicker ScheduledDateDP;
    @javafx.fxml.FXML
    private TableColumn < PreventiveMainteneceScheduling , String > TaskTypeTV;
    @javafx.fxml.FXML
    private TextField ScheduleIdTF;
    @javafx.fxml.FXML
    private TableColumn < PreventiveMainteneceScheduling , String > ScheduleIdTV;
    @javafx.fxml.FXML
    private TableView < PreventiveMainteneceScheduling > TableView;

    @javafx.fxml.FXML
    public void initialize() {

        TaskTypeCB.getItems().addAll("Routine Inspection", "Oil Change", "Filter Replacement");

        ScheduleIdTV.setCellValueFactory ( new PropertyValueFactory<>( " Schedule Id :   "));
        UnitIdTV.setCellValueFactory ( new PropertyValueFactory<>( " unit Id :    "));
        ScheduledDateTV.setCellValueFactory ( new PropertyValueFactory<>( "Scheduled date :   "));
        TaskTypeTV.setCellValueFactory ( new PropertyValueFactory<>( " Task Type :   "));
        AssignTechTV.setCellValueFactory ( new PropertyValueFactory<>( " assigned technecian :   "));


    }

    @javafx.fxml.FXML
    public void AddToTheTableButtonOnAction(ActionEvent actionEvent) {
    }
}