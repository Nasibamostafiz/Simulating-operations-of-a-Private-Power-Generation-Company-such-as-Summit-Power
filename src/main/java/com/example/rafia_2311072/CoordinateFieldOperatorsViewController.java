package com.example.rafia_2311072;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class CoordinateFieldOperatorsViewController
{
    @javafx.fxml.FXML
    private TableView<CoordinateFieldOperators> operatorsTableView;
    @javafx.fxml.FXML
    private TextField taskDescriptionTextArea;
    @javafx.fxml.FXML
    private TableColumn<CoordinateFieldOperators,String> statusCol;
    @javafx.fxml.FXML
    private ComboBox<String> statusComboBox;
    @javafx.fxml.FXML
    private TableColumn<CoordinateFieldOperators,String> operatorNameCol;
    @javafx.fxml.FXML
    private TextField operatorNameTextField;
    @javafx.fxml.FXML
    private Label totalTasksLabel;
    @javafx.fxml.FXML
    private TableColumn<CoordinateFieldOperators,String> taskDescriptionCol;
    @javafx.fxml.FXML
    private Label statusLabel;
    @javafx.fxml.FXML
    private TextField coordinationIdTextField;
    @javafx.fxml.FXML
    private TableColumn<CoordinateFieldOperators,Integer> coordinationIdCol;

    ObservableList<CoordinateFieldOperators> operatorList= FXCollections.observableArrayList();

    @javafx.fxml.FXML
    public void initialize() {
        statusComboBox.getItems().addAll("Pending", "In Progress", "Completed");

        coordinationIdCol.setCellValueFactory(new PropertyValueFactory<>("coordinationID"));
        operatorNameCol.setCellValueFactory(new PropertyValueFactory<>("operatorName"));
        taskDescriptionCol.setCellValueFactory(new PropertyValueFactory<>("taskDescription"));
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        operatorsTableView.setItems(operatorList);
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

    @javafx.fxml.FXML
    public void BackButtonOA(ActionEvent actionEvent) {
    }
}