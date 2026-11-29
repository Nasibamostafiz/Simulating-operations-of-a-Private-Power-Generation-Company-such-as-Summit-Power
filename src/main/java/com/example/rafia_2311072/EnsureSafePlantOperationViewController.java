package com.example.rafia_2311072;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class EnsureSafePlantOperationViewController
{
    @javafx.fxml.FXML
    private TextField hazardTypeTextField;
    @javafx.fxml.FXML
    private TextField safetyIDTextField;
    @javafx.fxml.FXML
    private TextField plantZoneTextField;
    @javafx.fxml.FXML
    private Label statusMessageLabel;
    @javafx.fxml.FXML
    private ComboBox<String> riskLevelComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> complianceStatusComboBox;
    @javafx.fxml.FXML
    private TableColumn<EnsureSafePlantOperation,String> plantZoneCol;
    @javafx.fxml.FXML
    private TableColumn<EnsureSafePlantOperation,String> riskLevelCol;
    @javafx.fxml.FXML
    private TableColumn<EnsureSafePlantOperation,String> complianceStatusCol;
    @javafx.fxml.FXML
    private TableView<EnsureSafePlantOperation> safetyTableView;
    @javafx.fxml.FXML
    private TableColumn<EnsureSafePlantOperation,String> hazardTypeCol;
    @javafx.fxml.FXML
    private TableColumn<EnsureSafePlantOperation,Integer> safetyIDCol;

    ObservableList<EnsureSafePlantOperation> safetyList= FXCollections.observableArrayList();

    @javafx.fxml.FXML
    public void initialize() {
        riskLevelComboBox.getItems().addAll("Low", "Medium", "High", "Critical");
        complianceStatusComboBox.getItems().addAll("Compliant", "Non-Compliant");

        safetyIDCol.setCellValueFactory(new PropertyValueFactory<>("safetyID"));
        plantZoneCol.setCellValueFactory(new PropertyValueFactory<>("plantZone"));
        hazardTypeCol.setCellValueFactory(new PropertyValueFactory<>("hazardType"));
        riskLevelCol.setCellValueFactory(new PropertyValueFactory<>("riskLabel"));
        complianceStatusCol.setCellValueFactory(new PropertyValueFactory<>("complianceStatus"));

        safetyTableView.setItems(safetyList);
    }

    @javafx.fxml.FXML
    public void UpdateStatusButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void ShowAllButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void AddRecordButtonOA(ActionEvent actionEvent) {
    }
}