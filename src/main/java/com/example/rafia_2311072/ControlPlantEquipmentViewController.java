package com.example.rafia_2311072;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class ControlPlantEquipmentViewController
{
    @javafx.fxml.FXML
    private TextField equipmentIdTextField;
    @javafx.fxml.FXML
    private TableColumn<ControlPlantEquipment,String> categoryColumn;
    @javafx.fxml.FXML
    private Label statusLabel;
    @javafx.fxml.FXML
    private TextField equipmentNameTextField;
    @javafx.fxml.FXML
    private ComboBox<String> categoryComboBox;
    @javafx.fxml.FXML
    private TableColumn<ControlPlantEquipment,Double> costColumn;
    @javafx.fxml.FXML
    private TableColumn<ControlPlantEquipment,String> nameColumn;
    @javafx.fxml.FXML
    private ComboBox<String> statusComboBox;
    @javafx.fxml.FXML
    private TableColumn<ControlPlantEquipment,String> statusColumn;
    @javafx.fxml.FXML
    private TableView<ControlPlantEquipment> equipmentTableView;
    @javafx.fxml.FXML
    private Label totalCostLabel;
    @javafx.fxml.FXML
    private TextField maintenanceCostTextField;
    @javafx.fxml.FXML
    private TableColumn<ControlPlantEquipment,Integer> idColumn;

    ObservableList<ControlPlantEquipment> equipmentList= FXCollections.observableArrayList();

    @javafx.fxml.FXML
    public void initialize() {
        categoryComboBox.getItems().addAll("Turbine", "Generator", "Boiler", "Pump");
        statusComboBox.getItems().addAll("Active", "Under Maintenance", "Inactive");

        idColumn.setCellValueFactory(new PropertyValueFactory<>("equipmentID"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("equipmentName"));
        categoryColumn.setCellValueFactory(new PropertyValueFactory<>("category"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
        costColumn.setCellValueFactory(new PropertyValueFactory<>("maintenanceCost"));

        equipmentTableView.setItems(equipmentList);
    }

    @javafx.fxml.FXML
    public void AddEquipmentButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void UpdateEquipmentButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void ClearEquipmentButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void DeleteEquipmentButtonOA(ActionEvent actionEvent) {
    }
}