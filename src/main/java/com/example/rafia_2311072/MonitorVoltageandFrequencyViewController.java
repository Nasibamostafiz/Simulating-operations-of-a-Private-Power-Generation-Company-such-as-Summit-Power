package com.example.rafia_2311072;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class MonitorVoltageandFrequencyViewController
{
    @javafx.fxml.FXML
    private TextField monitorIDTextField;
    @javafx.fxml.FXML
    private TableColumn<MonitorVoltageandFrequency,Double> frequencyHzColumn;
    @javafx.fxml.FXML
    private TableColumn<MonitorVoltageandFrequency,Double> voltageKVColumn;
    @javafx.fxml.FXML
    private TextField voltageKVTextField;
    @javafx.fxml.FXML
    private TableColumn<MonitorVoltageandFrequency,String> substationUnitColumn;
    @javafx.fxml.FXML
    private ComboBox<String> substationUnitComboBox;
    @javafx.fxml.FXML
    private TextField frequencyHzTextField;
    @javafx.fxml.FXML
    private ComboBox<String> stabilityStatusComboBox;
    @javafx.fxml.FXML
    private TableView<MonitorVoltageandFrequency> monitorTableView;
    @javafx.fxml.FXML
    private Label statusLabel;
    @javafx.fxml.FXML
    private TableColumn<MonitorVoltageandFrequency,Integer> monitorIDColumn;
    @javafx.fxml.FXML
    private TableColumn<MonitorVoltageandFrequency,String> stabilityStatusColumn;

    ObservableList<MonitorVoltageandFrequency> monitorList= FXCollections.observableArrayList();

    @javafx.fxml.FXML
    public void initialize() {
        substationUnitComboBox.getItems().addAll("Unit-1", "Unit-2", "Unit-3");
        stabilityStatusComboBox.getItems().addAll("Stable", "Fluctuating", "Critical");

        monitorIDColumn.setCellValueFactory(new PropertyValueFactory<>("monitorID"));
        substationUnitColumn.setCellValueFactory(new PropertyValueFactory<>("substationUnit"));
        voltageKVColumn.setCellValueFactory(new PropertyValueFactory<>("voltageKV"));
        frequencyHzColumn.setCellValueFactory(new PropertyValueFactory<>("frequencyHz"));
        stabilityStatusColumn.setCellValueFactory(new PropertyValueFactory<>("stabilityStatus"));

        monitorTableView.setItems(monitorList);

    }

    @javafx.fxml.FXML
    public void UpdateStatusButtonOA(ActionEvent actionEvent) {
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