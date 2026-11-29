package com.example.rafia_2311072;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class RecordRealTimeOperatingDataViewController
{
    @javafx.fxml.FXML
    private ComboBox<String> unitOfMeasureComboBox;
    @javafx.fxml.FXML
    private TableColumn<RecordRealTimeOperatingData,String> alertStatusCol;
    @javafx.fxml.FXML
    private TextField unitNameTextField;
    @javafx.fxml.FXML
    private TextField parameterNameTextField;
    @javafx.fxml.FXML
    private TableColumn<RecordRealTimeOperatingData,Integer> logIdCol;
    @javafx.fxml.FXML
    private ComboBox<String> alertStatusComboBox;
    @javafx.fxml.FXML
    private Label statusLabel;
    @javafx.fxml.FXML
    private TableColumn<RecordRealTimeOperatingData,String> parameterNameCol;
    @javafx.fxml.FXML
    private TextField recordedValueTextField;
    @javafx.fxml.FXML
    private TableColumn<RecordRealTimeOperatingData,Double> recordedValueCol;
    @javafx.fxml.FXML
    private TableColumn<RecordRealTimeOperatingData,String> unitOfMeasureCol;
    @javafx.fxml.FXML
    private TextField logIdTextField;
    @javafx.fxml.FXML
    private TableColumn<RecordRealTimeOperatingData,String> unitNameCol;
    @javafx.fxml.FXML
    private TableView<RecordRealTimeOperatingData> operatingDataTableView;

    ObservableList<RecordRealTimeOperatingData> operatingDatsList= FXCollections.observableArrayList();

    @javafx.fxml.FXML
    public void initialize() {
        unitOfMeasureComboBox.getItems().addAll("Bar", "RPM", "kW");
        alertStatusComboBox.getItems().addAll("Normal", "Warning", "Critical");

        logIdCol.setCellValueFactory(new PropertyValueFactory<>("logID"));
        unitNameCol.setCellValueFactory(new PropertyValueFactory<>("unitName"));
        parameterNameCol.setCellValueFactory(new PropertyValueFactory<>("parameterName"));
        recordedValueCol.setCellValueFactory(new PropertyValueFactory<>("recordedValue"));
        unitOfMeasureCol.setCellValueFactory(new PropertyValueFactory<>("unitOfMeasure"));
        alertStatusCol.setCellValueFactory(new PropertyValueFactory<>("alertStatus"));

        operatingDataTableView.setItems(operatingDatsList);
    }

    @javafx.fxml.FXML
    public void ClearButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void UpdateButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void AddButtonOA(ActionEvent actionEvent) {
    }
}