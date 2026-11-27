package com.example.finalproject.Nasiba_2311990;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class UnitStatusManagementController
{
    @javafx.fxml.FXML
    private TextField UnitIdTF;
    @javafx.fxml.FXML
    private TableColumn < UnitStatusManagement , Integer > UnitIdTV;
    @javafx.fxml.FXML
    private TableColumn < UnitStatusManagement , String > UpdatedByYV;
    @javafx.fxml.FXML
    private TableColumn < UnitStatusManagement , String > CurrentStatusComboBoxTV;
    @javafx.fxml.FXML
    private ComboBox < String >CurrentStatusCB;
    @javafx.fxml.FXML
    private TextField CapacityTF;
    @javafx.fxml.FXML
    private TableColumn < UnitStatusManagement , Integer > CapacityTV;
    @javafx.fxml.FXML
    private TextField UnitNameTF;
    @javafx.fxml.FXML
    private TableColumn < UnitStatusManagement , String > UnitNameTV;
    @javafx.fxml.FXML
    private TextField UpdatedByTF;
    @javafx.fxml.FXML
    private TableView < UnitStatusManagement > TableView;

    @javafx.fxml.FXML
    public void initialize() {

        CurrentStatusCB.getItems().addAll("Operational", "Standby", "Maintenance", "Shut Down");

        UnitIdTV.setCellValueFactory ( new PropertyValueFactory<>( " Unit ID :   "));
        UnitNameTV.setCellValueFactory ( new PropertyValueFactory<>( " Unit Name :     "));
        CapacityTV.setCellValueFactory ( new PropertyValueFactory<>( " Capacity :     "));
        CurrentStatusComboBoxTV.setCellValueFactory ( new PropertyValueFactory<>( " current status Combo Box : "));
        UpdatedByYV.setCellValueFactory ( new PropertyValueFactory<>( " Updated By :    "));


    }

    @javafx.fxml.FXML
    public void AddToTheTableButtonONAction(ActionEvent actionEvent) {
    }
}