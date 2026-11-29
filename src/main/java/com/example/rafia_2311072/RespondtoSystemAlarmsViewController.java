package com.example.rafia_2311072;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class RespondtoSystemAlarmsViewController
{
    @javafx.fxml.FXML
    private DatePicker alarmDatePicker;
    @javafx.fxml.FXML
    private TableColumn<RespondtoSystemAlarms,String> severityColumn;
    @javafx.fxml.FXML
    private TableColumn<RespondtoSystemAlarms,String> alarmTypeColumn;
    @javafx.fxml.FXML
    private TextField alarmIdTextField;
    @javafx.fxml.FXML
    private TableView<RespondtoSystemAlarms> alarmTableView;
    @javafx.fxml.FXML
    private ComboBox<String> severityComboBox;
    @javafx.fxml.FXML
    private TableColumn<RespondtoSystemAlarms,Integer> alarmIdColumn;
    @javafx.fxml.FXML
    private TableColumn<RespondtoSystemAlarms, LocalDate> alarmTimeColumn;
    @javafx.fxml.FXML
    private Label statusLabel;
    @javafx.fxml.FXML
    private ComboBox<String> alarmTypeComboBox;

    ObservableList<RespondtoSystemAlarms> alarmList = FXCollections.observableArrayList();

    @javafx.fxml.FXML
    public void initialize() {
        alarmTypeComboBox.getItems().addAll("Fire Alarm", "Security Breach", "System Overload");
        severityComboBox.getItems().addAll("Low", "Medium", "High", "Critical");

        alarmIdColumn.setCellValueFactory(new PropertyValueFactory<>("alarmID"));
        alarmTypeColumn.setCellValueFactory(new PropertyValueFactory<>("alarmType"));
        severityColumn.setCellValueFactory(new PropertyValueFactory<>("severity"));
        alarmTimeColumn.setCellValueFactory(new PropertyValueFactory<>("alarmTime"));

        alarmTableView.setItems(alarmList);
    }

    @javafx.fxml.FXML
    public void DeleteButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void ClearButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void AddButtonOA(ActionEvent actionEvent) {
    }
}