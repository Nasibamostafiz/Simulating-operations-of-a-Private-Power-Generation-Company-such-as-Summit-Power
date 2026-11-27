package com.example.finalproject.Nasiba_2311990;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class PostServiceClearenceController
{
    @javafx.fxml.FXML
    private TextField UnitIdTF;
    @javafx.fxml.FXML
    private TableColumn < PostServiceClearence , Integer > UnitIdTV;
    @javafx.fxml.FXML
    private TableColumn < PostServiceClearence , String > SafetyCheckTV;
    @javafx.fxml.FXML
    private DatePicker ClearanceDateDP;
    @javafx.fxml.FXML
    private TextField EngineerNameTF;
    @javafx.fxml.FXML
    private TableColumn < PostServiceClearence , String  > EngineerNameTV;
    @javafx.fxml.FXML
    private TextField ClearanceIdTF;
    @javafx.fxml.FXML
    private TableColumn < PostServiceClearence , Integer > ClearanceIdTV;
    @javafx.fxml.FXML
    private TableColumn < PostServiceClearence , Integer > ClearanceDateTV;
    @javafx.fxml.FXML
    private ComboBox < String > SafetyCheckStatusTF;
    @javafx.fxml.FXML
    private TableView < PostServiceClearence > TableView;

    @javafx.fxml.FXML
    public void initialize() {

        SafetyCheckStatusTF.getItems().addAll("Pass", "Fail", "Incomplete");


        ClearanceIdTV.setCellValueFactory ( new PropertyValueFactory<>( " Clearance Id :  "));
        UnitIdTV.setCellValueFactory ( new PropertyValueFactory<>( " Unit Id :  "));
        EngineerNameTV.setCellValueFactory ( new PropertyValueFactory<>( " Engineer Name :  "));
        SafetyCheckTV.setCellValueFactory ( new PropertyValueFactory<>( " Safety Check Status :  "));
        ClearanceDateTV.setCellValueFactory ( new PropertyValueFactory<>( " Clearance Date :  "));



    }

    @javafx.fxml.FXML
    public void AddToTheTableButtonOnAction(ActionEvent actionEvent) {
    }
}