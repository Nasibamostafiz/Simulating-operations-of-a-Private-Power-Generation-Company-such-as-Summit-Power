package com.example.finalproject.Nasiba_2311990;

import javafx.event.ActionEvent;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class DownTimeTrackingController
{
    @javafx.fxml.FXML
    private TableColumn < DownTimeTracking , Integer > DowntimeIdTV;
    @javafx.fxml.FXML
    private TextField UnitIdTF;
    @javafx.fxml.FXML
    private TextField ReasonTF;
    @javafx.fxml.FXML
    private TableColumn < DownTimeTracking , Integer > UnitIdTV;
    @javafx.fxml.FXML
    private TableColumn < DownTimeTracking , String > ReasonTV;
    @javafx.fxml.FXML
    private TableColumn < DownTimeTracking , String > DateTV;
    @javafx.fxml.FXML
    private TextField DownTimeIdTF;
    @javafx.fxml.FXML
    private DatePicker DateDP;
    @javafx.fxml.FXML
    private TextField DurationTF;
    @javafx.fxml.FXML
    private TableView < DownTimeTracking > TableView;
    @javafx.fxml.FXML
    private TableColumn < DownTimeTracking , String > DurationTV;

    @javafx.fxml.FXML
    public void initialize() {

        DowntimeIdTV . setCellValueFactory ( new PropertyValueFactory <> ( " Downtime Id : "));
        UnitIdTV. setCellValueFactory ( new PropertyValueFactory <> ( " Downtime Id : "));
        ReasonTV. setCellValueFactory ( new PropertyValueFactory <> ( " Downtime Id : "));
        DurationTV. setCellValueFactory ( new PropertyValueFactory <> ( " Downtime Id : "));
        DateTV. setCellValueFactory ( new PropertyValueFactory <> ( " Downtime Id : "));



    }

    @javafx.fxml.FXML
    public void AddtothetableButtonOnAction(ActionEvent actionEvent) {
    }
}