package com.example.rafia_2311072;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class MaintainStableOperationViewController
{
    @javafx.fxml.FXML
    private ComboBox<String> operationalStatusComboBox;
    @javafx.fxml.FXML
    private TableView<MaintainStableOperation> operationTableView;
    @javafx.fxml.FXML
    private TableColumn<MaintainStableOperation,Integer> operationIDCol;
    @javafx.fxml.FXML
    private TableColumn<MaintainStableOperation,String> operationalStatusCol;
    @javafx.fxml.FXML
    private TextField preventiveActionTextField;
    @javafx.fxml.FXML
    private TextField plantUnitTextField;
    @javafx.fxml.FXML
    private TableColumn<MaintainStableOperation,String> preventiveActionCol;
    @javafx.fxml.FXML
    private TableColumn<MaintainStableOperation,String> plantUnitCol;
    @javafx.fxml.FXML
    private Label statusLabel;
    @javafx.fxml.FXML
    private TextField operationIDTextField;

    ObservableList<MaintainStableOperation> operationList= FXCollections.observableArrayList();

    @javafx.fxml.FXML
    public void initialize() {
        operationalStatusComboBox.getItems().addAll("Normal", "Warning", "Critical");

        operationIDCol.setCellValueFactory(new PropertyValueFactory<>("operationID"));
        plantUnitCol.setCellValueFactory(new PropertyValueFactory<>("plantUnit"));
        operationalStatusCol.setCellValueFactory(new PropertyValueFactory<>("operationalStatus"));
        preventiveActionCol.setCellValueFactory(new PropertyValueFactory<>("preventiveAction"));

        operationTableView.setItems(operationList);
    }

    @javafx.fxml.FXML
    public void UpdateStatusButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void DeleteButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void AddButtonOA(ActionEvent actionEvent) {
    }
}