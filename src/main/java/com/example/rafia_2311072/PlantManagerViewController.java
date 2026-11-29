package com.example.rafia_2311072;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class PlantManagerViewController
{
    @javafx.fxml.FXML
    private TableView<PlantManager> plantManagerTableView;
    @javafx.fxml.FXML
    private TableColumn<PlantManager,String> nameColumn;
    @javafx.fxml.FXML
    private TextField managerIdTextField;
    @javafx.fxml.FXML
    private TextField nameTextField;
    @javafx.fxml.FXML
    private TableColumn<PlantManager,String> departmentColumn;
    @javafx.fxml.FXML
    private Label statusLabel;
    @javafx.fxml.FXML
    private ComboBox<String> departmentComboBox;
    @javafx.fxml.FXML
    private TableColumn<PlantManager,Integer> managerIdColumn;

    ObservableList<PlantManager> managerList= FXCollections.observableArrayList();

    @javafx.fxml.FXML
    public void initialize() {
        departmentComboBox.getItems().addAll("Production", "Quality Control", "Maintenance");

        managerIdColumn.setCellValueFactory(new PropertyValueFactory<>("managerID"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        departmentColumn.setCellValueFactory(new PropertyValueFactory<>("department"));

        plantManagerTableView.setItems(managerList);
    }

    @javafx.fxml.FXML
    public void UpdateStatusButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void ClearButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void AddManagerButtonOA(ActionEvent actionEvent) {
    }
}