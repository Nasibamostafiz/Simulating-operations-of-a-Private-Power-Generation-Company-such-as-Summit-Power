package com.example.rafia_2311072;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class EnsuresmoothdailyadministrationViewController
{
    @javafx.fxml.FXML
    private TableColumn<Ensuresmoothdailyadministration,String> departmentCol;
    @javafx.fxml.FXML
    private TableColumn<Ensuresmoothdailyadministration,String> statusCol;
    @javafx.fxml.FXML
    private ComboBox<String> statusComboBox;
    @javafx.fxml.FXML
    private TableColumn<Ensuresmoothdailyadministration,Integer> adminTaskIdCol;
    @javafx.fxml.FXML
    private TextField adminTaskIdTextField;
    @javafx.fxml.FXML
    private Label totalTasksLabel;
    @javafx.fxml.FXML
    private TextField taskTitleTextField;
    @javafx.fxml.FXML
    private ComboBox<String> departmentComboBox;
    @javafx.fxml.FXML
    private Label statusLabel;
    @javafx.fxml.FXML
    private TableView<Ensuresmoothdailyadministration> adminTaskTableView;
    @javafx.fxml.FXML
    private TableColumn<Ensuresmoothdailyadministration,String> taskTitleCol;

    ObservableList<Ensuresmoothdailyadministration> taskList= FXCollections.observableArrayList();

    @javafx.fxml.FXML
    public void initialize() {
        departmentComboBox.getItems().addAll("HR", "Finance", "IT");
        statusComboBox.getItems().addAll("Pending", "In Progress", "Completed");

        adminTaskIdCol.setCellValueFactory(new PropertyValueFactory<>("adminTaskID"));
        departmentCol.setCellValueFactory(new PropertyValueFactory<>("department"));
        taskTitleCol.setCellValueFactory(new PropertyValueFactory<>("taskTitle"));
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        adminTaskTableView.setItems(taskList);
    }

    @javafx.fxml.FXML
    public void UpdateStatusButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void ClearButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void AddButtonOA(ActionEvent actionEvent) {
    }
}