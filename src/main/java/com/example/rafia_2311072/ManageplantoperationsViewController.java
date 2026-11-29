package com.example.rafia_2311072;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class ManageplantoperationsViewController
{
    @javafx.fxml.FXML
    private TextField actualOutputTextField;
    @javafx.fxml.FXML
    private TableColumn<Manageplantoperations,String> supervisorNameCol;
    @javafx.fxml.FXML
    private TextField targetOutputTextField;
    @javafx.fxml.FXML
    private TableColumn<Manageplantoperations,Integer> targetOutputCol;
    @javafx.fxml.FXML
    private TableColumn<Manageplantoperations,Integer> actualOutputCol;
    @javafx.fxml.FXML
    private Label statusLabel;
    @javafx.fxml.FXML
    private TableView<Manageplantoperations> plantOperationsTableView;
    @javafx.fxml.FXML
    private TextField plantIdTextField;
    @javafx.fxml.FXML
    private ComboBox<String> plantSectionComboBox;
    @javafx.fxml.FXML
    private TextField supervisorNameTextField;
    @javafx.fxml.FXML
    private TableColumn<Manageplantoperations,String> operationStatusCol;
    @javafx.fxml.FXML
    private TableColumn<Manageplantoperations,String> plantSectionCol;
    @javafx.fxml.FXML
    private ComboBox<String> operationStatusComboBox;
    @javafx.fxml.FXML
    private TableColumn<Manageplantoperations,Integer> plantIdCol;

    ObservableList<Manageplantoperations> operationList= FXCollections.observableArrayList();

    @javafx.fxml.FXML
    public void initialize() {
        plantSectionComboBox.getItems().addAll("Assembly Line", "Packaging", "Quality Control");
        operationStatusComboBox.getItems().addAll("Running", "Maintenance", "Stopped");

        plantIdCol.setCellValueFactory(new PropertyValueFactory<>("plantID"));
        plantSectionCol.setCellValueFactory(new PropertyValueFactory<>("plantSection"));
        supervisorNameCol.setCellValueFactory(new PropertyValueFactory<>("supervisorName"));
        targetOutputCol.setCellValueFactory(new PropertyValueFactory<>("targetOutput"));
        actualOutputCol.setCellValueFactory(new PropertyValueFactory<>("actualOutput"));
        operationStatusCol.setCellValueFactory(new PropertyValueFactory<>("operationStatus"));

        plantOperationsTableView.setItems(operationList);
    }

    @javafx.fxml.FXML
    public void UpdateStatusButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void DeleteButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void FilteroperationStatusComboBox(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void FilterButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void AddOperationButtonOA(ActionEvent actionEvent) {
    }
}