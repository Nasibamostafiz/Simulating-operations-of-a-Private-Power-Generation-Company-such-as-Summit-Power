package com.example.rafia_2311072;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class MonitorPowerGenerationViewController
{
    @javafx.fxml.FXML
    private ComboBox<String> operationalStatusComboBox;
    @javafx.fxml.FXML
    private TableColumn<MonitorPowerGeneration,String> nameColumn;
    @javafx.fxml.FXML
    private TableColumn<MonitorPowerGeneration,String> statusColumn;
    @javafx.fxml.FXML
    private TextField generatorIdTextField;
    @javafx.fxml.FXML
    private TextField generatorNameTextField;
    @javafx.fxml.FXML
    private ComboBox<String> energySourceComboBox;
    @javafx.fxml.FXML
    private TableView<MonitorPowerGeneration> powerGenerationTableView;
    @javafx.fxml.FXML
    private Label statusLabel;
    @javafx.fxml.FXML
    private TableColumn<MonitorPowerGeneration,Integer> idColumn;
    @javafx.fxml.FXML
    private TableColumn<MonitorPowerGeneration,String> sourceColumn;

    ObservableList<MonitorPowerGeneration> generatorList= FXCollections.observableArrayList();

    @javafx.fxml.FXML
    public void initialize() {
        energySourceComboBox.getItems().addAll("Solar", "Wind", "Hydro");
        operationalStatusComboBox.getItems().addAll("Active", "Inactive");

        idColumn.setCellValueFactory(new PropertyValueFactory<>("generatorID"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("generatorName"));
        sourceColumn.setCellValueFactory(new PropertyValueFactory<>("energySource"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("operationalStatus"));

        powerGenerationTableView.setItems(generatorList);
    }

    @javafx.fxml.FXML
    public void UpdateStatusButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void ClearButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void AddGeneratorButtonOA(ActionEvent actionEvent) {
    }
}