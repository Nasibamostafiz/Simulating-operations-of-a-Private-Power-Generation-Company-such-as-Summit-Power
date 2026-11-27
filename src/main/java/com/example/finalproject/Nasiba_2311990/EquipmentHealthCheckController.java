package com.example.finalproject.Nasiba_2311990;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class EquipmentHealthCheckController
{
    @javafx.fxml.FXML
    private ComboBox < String > OperationalStatusCB;
    @javafx.fxml.FXML
    private TableColumn < EquipmentHealthCheck , Integer > UnitIdTV;
    @javafx.fxml.FXML
    private TextField UnitidTF;
    @javafx.fxml.FXML
    private TableColumn < EquipmentHealthCheck , String > OperationalStatusTV;
    @javafx.fxml.FXML
    private TextField TemperatureTF;
    @javafx.fxml.FXML
    private TextField ValidationLevelTF;
    @javafx.fxml.FXML
    private TableColumn < EquipmentHealthCheck , Integer > TemperatureTV;
    @javafx.fxml.FXML
    private TableColumn < EquipmentHealthCheck , String > ValidationLevelTV;
    @javafx.fxml.FXML
    private TextField EquipmentNameTF;
    @javafx.fxml.FXML
    private TableColumn < EquipmentHealthCheck , String > EquipmentNameTV;
    @javafx.fxml.FXML
    private TableView < EquipmentHealthCheck > Tableview;

    @javafx.fxml.FXML
    public void initialize() {

        OperationalStatusCB. getItems() . addAll( "Healthy", "Warning", "Critical") ;

        UnitIdTV.setCellValueFactory ( new PropertyValueFactory<>( " Unit Id :  "));
        EquipmentNameTV.setCellValueFactory ( new PropertyValueFactory <> ( " Equipment Name : "));
        TemperatureTV.setCellValueFactory ( new PropertyValueFactory <> ( " Temperature:  "));
        ValidationLevelTV.setCellValueFactory ( new PropertyValueFactory <> ( " Validation level : "));
        OperationalStatusTV.setCellValueFactory ( new PropertyValueFactory <> ( " Operational Status : "));


    }

    @javafx.fxml.FXML
    public void AddToTheTableButtonOnAction(ActionEvent actionEvent){    }
}