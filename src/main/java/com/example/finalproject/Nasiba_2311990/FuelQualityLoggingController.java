package com.example.finalproject.Nasiba_2311990;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class FuelQualityLoggingController
{
    @javafx.fxml.FXML
    private TableColumn < FuelQualityLogging , Integer > BatchIdTV;
    @javafx.fxml.FXML
    private TableColumn < FuelQualityLogging , Integer > SalcontentTV;
    @javafx.fxml.FXML
    private ComboBox < String > FuelTypeCB;
    @javafx.fxml.FXML
    private TextField SulContentTF;
    @javafx.fxml.FXML
    private TableColumn < FuelQualityLogging , Integer > CalValueTV;
    @javafx.fxml.FXML
    private ComboBox < String > LabResultCB;
    @javafx.fxml.FXML
    private TextField PoIdTF;
    @javafx.fxml.FXML
    private TableColumn < FuelQualityLogging , String > LabResultTV;
    @javafx.fxml.FXML
    private TextField CalVaueTF;
    @javafx.fxml.FXML
    private TextField BatchIdTF;
    @javafx.fxml.FXML
    private TableColumn < FuelQualityLogging , String > FuelTypeTV;
    @javafx.fxml.FXML
    private TableColumn < FuelQualityLogging , Integer > PoIdTV;
    @javafx.fxml.FXML
    private TableView < FuelQualityLogging > TableView;

    @javafx.fxml.FXML
    public void initialize() {

        // " disel " , " natural Oil " , " Gas "

        LabResultCB.getItems().addAll(" disel " , " natural Oil " , " Gas ");

        BatchIdTV.setCellValueFactory ( new PropertyValueFactory<>( " Batch Id : "));
        PoIdTV.setCellValueFactory ( new PropertyValueFactory<>( " Po Id :  "));
        FuelTypeTV.setCellValueFactory ( new PropertyValueFactory<>( " Fuel Type :   "));
        CalValueTV.setCellValueFactory ( new PropertyValueFactory<>( " calorific Value :   "));
        SalcontentTV.setCellValueFactory ( new PropertyValueFactory<>( " sulfur Content :   "));
        LabResultTV.setCellValueFactory ( new PropertyValueFactory<>( " Lab Result :  "));





    }

    @javafx.fxml.FXML
    public void AddToTheTableButtonOnAction(ActionEvent actionEvent) {
    }
}