package com.example.rafia_2311072;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class CoordinateMaintenanceActivitiesViewController
{
    @javafx.fxml.FXML
    private TableColumn<CoordinateMaintenanceActivities,String> typeCol;
    @javafx.fxml.FXML
    private TableView<CoordinateMaintenanceActivities> maintenanceTableView;
    @javafx.fxml.FXML
    private TableColumn<CoordinateMaintenanceActivities,Integer> idCol;
    @javafx.fxml.FXML
    private TableColumn<CoordinateMaintenanceActivities, LocalDate> dateCol;
    @javafx.fxml.FXML
    private TableColumn<CoordinateMaintenanceActivities,String> statusCol;
    @javafx.fxml.FXML
    private DatePicker maintenanceDateDP;
    @javafx.fxml.FXML
    private Label FilterLabel;
    @javafx.fxml.FXML
    private Label MassageLabel;
    @javafx.fxml.FXML
    private ComboBox<String> statusCB;
    @javafx.fxml.FXML
    private TextField maintenanceIdTF;
    @javafx.fxml.FXML
    private ComboBox<String> maintenanceTypeCB;

    ObservableList<CoordinateMaintenanceActivities> maintenanceList= FXCollections.observableArrayList();

    @javafx.fxml.FXML
    public void initialize() {
        maintenanceTypeCB.getItems().addAll("Electrical", "Plumbing");
        statusCB.getItems().addAll("Pending", "Ongoing", "Completed");

        idCol.setCellValueFactory(new PropertyValueFactory<>("maintenanceID"));
        typeCol.setCellValueFactory(new PropertyValueFactory<>("maintenanceType"));
        dateCol.setCellValueFactory(new PropertyValueFactory<>("maintenanceDate"));
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        maintenanceTableView.setItems(maintenanceList);
    }

    @javafx.fxml.FXML
    public void UpdateStatusButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void DeleteButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void ClearButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void AddMaintenanceButtonOA(ActionEvent actionEvent) {
    }
}