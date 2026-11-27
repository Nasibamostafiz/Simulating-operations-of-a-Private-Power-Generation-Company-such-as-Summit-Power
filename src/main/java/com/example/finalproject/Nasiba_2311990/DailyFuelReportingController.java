package com.example.finalproject.Nasiba_2311990;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class DailyFuelReportingController
{
    @javafx.fxml.FXML
    private TableColumn < DailyFuelReporting , String > RemarkTV;
    @javafx.fxml.FXML
    private TextField TotalConsumedTF;
    @javafx.fxml.FXML
    private TextField ClosingStockTF;
    @javafx.fxml.FXML
    private ComboBox < String > FuelTypeCB;
    @javafx.fxml.FXML
    private TextField ReportIdTF;
    @javafx.fxml.FXML
    private TextField RemarkTF;
    @javafx.fxml.FXML
    private DatePicker ReportDateDP;
    @javafx.fxml.FXML
    private TableColumn < DailyFuelReporting , Integer > TotalConsumedTV;
    @javafx.fxml.FXML
    private TableColumn < DailyFuelReporting , String > ClosingStockTV;
    @javafx.fxml.FXML
    private TableColumn < DailyFuelReporting , String > FuelTypeTV;
    @javafx.fxml.FXML
    private TableColumn < DailyFuelReporting , Integer > ReportIdTV;
    @javafx.fxml.FXML
    private TableColumn < DailyFuelReporting , Integer > ReportDateTV;
    @javafx.fxml.FXML
    private TableView < DailyFuelReporting > TableView;

    @FXML
    public void initialize() {



        FuelTypeCB . getItems() . addAll(  " disel " , " natural Oil " , " Gas "  ) ;

        ReportIdTV.setCellValueFactory(new PropertyValueFactory<>("Report Id :" ));
        ReportDateTV.setCellValueFactory(new PropertyValueFactory<>("Report Date : " ));
        TotalConsumedTV.setCellValueFactory(new PropertyValueFactory<>("Total consumed : " ));
        ClosingStockTV.setCellValueFactory(new PropertyValueFactory<>("closing Stock :" ));
        FuelTypeTV.setCellValueFactory(new PropertyValueFactory<>("Fuel Type : " ));
        RemarkTV.setCellValueFactory(new PropertyValueFactory<>("Remark : " ));







    }

    @javafx.fxml.FXML
    public void AddToTheTableButtonOnAction(ActionEvent actionEvent) {
    }
}