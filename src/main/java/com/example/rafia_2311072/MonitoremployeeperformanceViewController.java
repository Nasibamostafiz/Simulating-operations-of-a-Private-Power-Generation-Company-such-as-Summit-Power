package com.example.rafia_2311072;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class MonitoremployeeperformanceViewController
{
    @javafx.fxml.FXML
    private TextField performanceScoreTextField;
    @javafx.fxml.FXML
    private TableColumn<Monitoremployeeperformance,String> ratingColumn;
    @javafx.fxml.FXML
    private ComboBox<String> performanceRatingComboBox;
    @javafx.fxml.FXML
    private TableView<Monitoremployeeperformance> performanceTableView;
    @javafx.fxml.FXML
    private TableColumn<Monitoremployeeperformance,String> nameColumn;
    @javafx.fxml.FXML
    private TableColumn<Monitoremployeeperformance,Double> scoreColumn;
    @javafx.fxml.FXML
    private TextField employeeNameTextField;
    @javafx.fxml.FXML
    private TableColumn<Monitoremployeeperformance,String> departmentColumn;
    @javafx.fxml.FXML
    private ComboBox<String> departmentComboBox;
    @javafx.fxml.FXML
    private Label statusLabel;
    @javafx.fxml.FXML
    private TextField employeeIdTextField;
    @javafx.fxml.FXML
    private TableColumn<Monitoremployeeperformance,Integer> idColumn;

    ObservableList<Monitoremployeeperformance> performanceList= FXCollections.observableArrayList();

    @javafx.fxml.FXML
    public void initialize() {
        departmentComboBox.getItems().addAll("IT", "HR", "Finance");
        performanceRatingComboBox.getItems().addAll("Excellent", "Good", "Average");

        idColumn.setCellValueFactory(new PropertyValueFactory<>("employeeID"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("employeeName"));
        departmentColumn.setCellValueFactory(new PropertyValueFactory<>("department"));
        scoreColumn.setCellValueFactory(new PropertyValueFactory<>("performanceScore"));
        ratingColumn.setCellValueFactory(new PropertyValueFactory<>("performanceRating"));

        performanceTableView.setItems(performanceList);
    }

    @javafx.fxml.FXML
    public void DeleteButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void ClearButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void AddPerformanceButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void UpdatePerformanceButtonOA(ActionEvent actionEvent) {
    }
}