package com.example.finalproject.Nasiba_2311990;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class SparePartsRequisitionController
{
    @javafx.fxml.FXML
    private DatePicker ReqDateDP;
    @javafx.fxml.FXML
    private TableColumn < SparePartsRequisition , Integer > UnitIdTv;
    @javafx.fxml.FXML
    private TableColumn < SparePartsRequisition , Integer > ReqIdTV;
    @javafx.fxml.FXML
    private TextField PartnameTF;
    @javafx.fxml.FXML
    private TextField QuantityTF;
    @javafx.fxml.FXML
    private TextField reqIdTF;
    @javafx.fxml.FXML
    private TextField UnitIDTF;
    @javafx.fxml.FXML
    private TableColumn < SparePartsRequisition , Integer > ReqDateTV;
    @javafx.fxml.FXML
    private TableColumn < SparePartsRequisition , String > PartnameTV;
    @javafx.fxml.FXML
    private TableColumn < SparePartsRequisition , String > UrgencyTV;
    @javafx.fxml.FXML
    private TableColumn < SparePartsRequisition , String > QuantityTV;
    @javafx.fxml.FXML
    private ComboBox < String > UrgencyCB;
    @javafx.fxml.FXML
    private TableView < SparePartsRequisition > TableView;

    @javafx.fxml.FXML
    public void initialize() {

        UrgencyCB.getItems().addAll("Low", "Medium", "High", "Critical");

        ReqIdTV.setCellValueFactory ( new PropertyValueFactory<>( " Requisition ID :   "));
        UnitIdTv.setCellValueFactory ( new PropertyValueFactory<>( " UnitID :   "));
        PartnameTV.setCellValueFactory ( new PropertyValueFactory<>( " Part Name :   "));
        QuantityTV.setCellValueFactory ( new PropertyValueFactory<>( " Quantity :  "));
        UrgencyTV.setCellValueFactory ( new PropertyValueFactory<>( " urgency :   "));
        ReqDateTV.setCellValueFactory ( new PropertyValueFactory<>( " Request Date :  "));


    }

    @javafx.fxml.FXML
    public void AddToTheTableButtonONAction(ActionEvent actionEvent) {
    }
}