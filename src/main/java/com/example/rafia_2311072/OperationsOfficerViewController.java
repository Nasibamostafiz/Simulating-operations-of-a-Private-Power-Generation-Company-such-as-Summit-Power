package com.example.rafia_2311072;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class OperationsOfficerViewController
{
    @javafx.fxml.FXML
    private TableColumn<OperationsOfficer,String> nameColumn;
    @javafx.fxml.FXML
    private TextField officerIdTextField;
    @javafx.fxml.FXML
    private TextField nameTextField;
    @javafx.fxml.FXML
    private TableView<OperationsOfficer> officerTableView;
    @javafx.fxml.FXML
    private TableColumn<OperationsOfficer,String> shiftColumn;
    @javafx.fxml.FXML
    private ComboBox<String> shiftComboBox;
    @javafx.fxml.FXML
    private Label statusLabel;
    @javafx.fxml.FXML
    private TableColumn<OperationsOfficer,Integer> idColumn;

    ObservableList<OperationsOfficer> officerList= FXCollections.observableArrayList();

    @javafx.fxml.FXML
    public void initialize() {
        shiftComboBox.getItems().addAll("Day", "Night");

        idColumn.setCellValueFactory(new PropertyValueFactory<>("officerID"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        shiftColumn.setCellValueFactory(new PropertyValueFactory<>("shift"));

        officerTableView.setItems(officerList);
    }

    @javafx.fxml.FXML
    public void UpdateStatusButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void AddOfficerButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void DeleteButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void ClearButtonOA(ActionEvent actionEvent) {
    }
}