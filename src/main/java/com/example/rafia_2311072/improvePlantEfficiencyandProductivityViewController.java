package com.example.rafia_2311072;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class improvePlantEfficiencyandProductivityViewController
{
    @javafx.fxml.FXML
    private TableColumn<improvePlantEfficiencyandProductivity,String> processNameColumn;
    @javafx.fxml.FXML
    private TextField currentOutputTextField;
    @javafx.fxml.FXML
    private TableColumn<improvePlantEfficiencyandProductivity,Double> targetRateColumn;
    @javafx.fxml.FXML
    private Label StatusLabel;
    @javafx.fxml.FXML
    private ComboBox<String> statusComboBox;
    @javafx.fxml.FXML
    private TableColumn<improvePlantEfficiencyandProductivity,String> statusColumn;
    @javafx.fxml.FXML
    private TextField targetOutputTextField;
    @javafx.fxml.FXML
    private TextField initiativeIdTextField;
    @javafx.fxml.FXML
    private TextField processNameTextField;
    @javafx.fxml.FXML
    private TableView<improvePlantEfficiencyandProductivity> efficiencyTableView;
    @javafx.fxml.FXML
    private TableColumn<improvePlantEfficiencyandProductivity,Double> currentRateColumn;
    @javafx.fxml.FXML
    private TableColumn<improvePlantEfficiencyandProductivity,Integer> idColumn;

    ObservableList<improvePlantEfficiencyandProductivity> initiativeList= FXCollections.observableArrayList();

    @javafx.fxml.FXML
    public void initialize() {
        statusComboBox.getItems().addAll("Planned", "In Progress", "Completed");

        idColumn.setCellValueFactory(new PropertyValueFactory<>("initiativeID"));
        processNameColumn.setCellValueFactory(new PropertyValueFactory<>("processName"));
        currentRateColumn.setCellValueFactory(new PropertyValueFactory<>("currentOutputRate"));
        targetRateColumn.setCellValueFactory(new PropertyValueFactory<>("targetOutputRate"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));

        efficiencyTableView.setItems(initiativeList);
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