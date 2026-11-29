package com.example.rafia_2311072;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class EnsureSafetyandComplianceViewController
{
    @javafx.fxml.FXML
    private Label expiredCountLabel;
    @javafx.fxml.FXML
    private Label totalRecordsLabel;
    @javafx.fxml.FXML
    private ComboBox<String> filterStatusComboBox;
    @javafx.fxml.FXML
    private TableColumn<EnsureSafetyandCompliance,String> complianceStatusColumn;
    @javafx.fxml.FXML
    private TableColumn<EnsureSafetyandCompliance, LocalDate> expiryDateColumn;
    @javafx.fxml.FXML
    private DatePicker expiryDatePicker;
    @javafx.fxml.FXML
    private ComboBox<String> filterDepartmentComboBox;
    @javafx.fxml.FXML
    private TextField complianceIdTextField;
    @javafx.fxml.FXML
    private TextField regulationStandardTextField;
    @javafx.fxml.FXML
    private ComboBox<String> departmentComboBox;
    @javafx.fxml.FXML
    private TableColumn<EnsureSafetyandCompliance,Integer> complianceIdColumn;
    @javafx.fxml.FXML
    private TableColumn<EnsureSafetyandCompliance,String> regulationStandardColumn;
    @javafx.fxml.FXML
    private ComboBox<String> complianceStatusComboBox;
    @javafx.fxml.FXML
    private TableColumn<EnsureSafetyandCompliance,String> departmentColumn;
    @javafx.fxml.FXML
    private TableView<EnsureSafetyandCompliance> complianceTableView;

    ObservableList<EnsureSafetyandCompliance> complienceList= FXCollections.observableArrayList();

    @javafx.fxml.FXML
    public void initialize() {
        departmentComboBox.getItems().addAll("Production", "HR", "IT");
        complianceStatusComboBox.getItems().addAll("Compliant", "Non-Compliant", "Pending");

        filterDepartmentComboBox.getItems().addAll("Production", "HR", "IT");
        filterStatusComboBox.getItems().addAll("Compliant", "Non-Compliant", "Pending");

        complianceIdColumn.setCellValueFactory(new PropertyValueFactory<>("complianceID"));
        regulationStandardColumn.setCellValueFactory(new PropertyValueFactory<>("regulationStandard"));
        departmentColumn.setCellValueFactory(new PropertyValueFactory<>("department"));
        complianceStatusColumn.setCellValueFactory(new PropertyValueFactory<>("complianceStatus"));
        expiryDateColumn.setCellValueFactory(new PropertyValueFactory<>("expiryDate"));

        complianceTableView.setItems(complienceList);
    }

    @javafx.fxml.FXML
    public void UpdateStatusButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void ClearButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void FilterButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void AddRecordButtonOA(ActionEvent actionEvent) {
    }
}