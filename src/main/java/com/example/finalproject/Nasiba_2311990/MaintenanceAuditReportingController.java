package com.example.finalproject.Nasiba_2311990;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class MaintenanceAuditReportingController
{
    @javafx.fxml.FXML
    private ComboBox < String > ComplianceStatusCB;
    @javafx.fxml.FXML
    private TextField UnitIdTF;
    @javafx.fxml.FXML
    private TableColumn < MaintenanceAuditReporting , Integer > UnitIdTV;
    @javafx.fxml.FXML
    private TableColumn < MaintenanceAuditReporting , String > ComplianceStatusTV;
    @javafx.fxml.FXML
    private TextField AuditIdTF;
    @javafx.fxml.FXML
    private TextField AuditorRemarkTF;
    @javafx.fxml.FXML
    private TableColumn < MaintenanceAuditReporting , Integer > AuditIdTV;
    @javafx.fxml.FXML
    private TableColumn < MaintenanceAuditReporting , Integer > AuditorRemarkTV;
    @javafx.fxml.FXML
    private DatePicker AuditDateDP;
    @javafx.fxml.FXML
    private TableView < MaintenanceAuditReporting > TableView;
    @javafx.fxml.FXML
    private TableColumn < MaintenanceAuditReporting , Integer > AudutDateTV;

    @javafx.fxml.FXML
    public void initialize() {


        ComplianceStatusCB.getItems().addAll("Compliant", "Non-Compliant", "Needs Action");


        AuditIdTV.setCellValueFactory ( new PropertyValueFactory<>( " Alert Id : "));
        UnitIdTV.setCellValueFactory ( new PropertyValueFactory<>( "Unit ID :  "));
        ComplianceStatusTV.setCellValueFactory ( new PropertyValueFactory<>( " compliance Status :  "));
        AudutDateTV.setCellValueFactory ( new PropertyValueFactory<>( " Audit Date :  "));
        AuditorRemarkTV.setCellValueFactory ( new PropertyValueFactory<>( " Auditor Remark :  "));




    }

    @javafx.fxml.FXML
    public void AddToTheTableButtonOnAction(ActionEvent actionEvent) {
    }
}