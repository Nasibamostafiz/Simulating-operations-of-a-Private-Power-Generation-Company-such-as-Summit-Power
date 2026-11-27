package com.example.finalproject.Nasiba_2311990;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class FaultLoggingController
{
    @javafx.fxml.FXML
    private TableColumn < FaultLogging , Integer > UnitIdTV;
    @javafx.fxml.FXML
    private TableColumn < FaultLogging , String > SeverityCBTV;
    @javafx.fxml.FXML
    private TableColumn < FaultLogging , Integer > DowntimeHourTV;
    @javafx.fxml.FXML
    private TextField DescriptionTF;
    @javafx.fxml.FXML
    private TableColumn < FaultLogging , String > FaultIdTV;
    @javafx.fxml.FXML
    private TextField UnitIdTF;
    @javafx.fxml.FXML
    private TextField DowentimHourTF;
    @javafx.fxml.FXML
    private TableColumn < FaultLogging , Integer > ReportedDateTV;
    @javafx.fxml.FXML
    private TableColumn < FaultLogging , String > ClearedTV;
    @javafx.fxml.FXML
    private TextField FautlIDTF;
    @javafx.fxml.FXML
    private ComboBox < String > severityCB;
    @javafx.fxml.FXML
    private DatePicker ReportedDateDP;
    @javafx.fxml.FXML
    private CheckBox ClearedCBox;
    @javafx.fxml.FXML
    private TableColumn < FaultLogging , String > DescribtionTV;
    @javafx.fxml.FXML
    private TableView < FaultLogging > TableView;

    @javafx.fxml.FXML
    public void initialize() {

        severityCB.getItems().addAll("Low", "Medium", "High", "Critical");


        FaultIdTV.setCellValueFactory ( new PropertyValueFactory<>( " Fault Id :   "));
        UnitIdTV.setCellValueFactory ( new PropertyValueFactory<>( " Unit Id :  "));
        SeverityCBTV.setCellValueFactory ( new PropertyValueFactory<>( " Severity Comboobox : "));
        DescribtionTV.setCellValueFactory ( new PropertyValueFactory<>( " Description :  "));
        ReportedDateTV.setCellValueFactory ( new PropertyValueFactory<>( " reported Date :  "));
        DowntimeHourTV.setCellValueFactory ( new PropertyValueFactory<>( " Downtime Hours : "));
        ClearedTV.setCellValueFactory ( new PropertyValueFactory<>( " Cleared  "));



    }

    @javafx.fxml.FXML
    public void AddToTheTableButtonOnActin(ActionEvent actionEvent) {
    }
}