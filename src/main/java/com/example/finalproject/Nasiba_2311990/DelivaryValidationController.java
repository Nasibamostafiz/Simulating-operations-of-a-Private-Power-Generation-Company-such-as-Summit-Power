package com.example.finalproject.Nasiba_2311990;

import javafx.event.ActionEvent;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class DelivaryValidationController
{
    @javafx.fxml.FXML
    private TableColumn < DelivaryValidation , String > StatusTV;
    @javafx.fxml.FXML
    private Label StatusLable;
    @javafx.fxml.FXML
    private TableColumn < DelivaryValidation , String > FuelTypeTV;
    @javafx.fxml.FXML
    private TableColumn < DelivaryValidation , Integer > UnitPieceTV;
    @javafx.fxml.FXML
    private TableColumn < DelivaryValidation , String > supplierTV;
    @javafx.fxml.FXML
    private TableColumn < DelivaryValidation , Integer > OrderDataTV;
    @javafx.fxml.FXML
    private TableColumn < DelivaryValidation , Integer > PoIdTV;
    @javafx.fxml.FXML
    private TableColumn < DelivaryValidation , Integer > OrderedQtyTV;
    @javafx.fxml.FXML
    private TableView < DelivaryValidation  > TableView;
    @javafx.fxml.FXML
    private TableColumn < DelivaryValidation , Integer > recievedQtyTV;
    @javafx.fxml.FXML
    private TextField recievedQtyTF;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void DelivaryValidationButtonOnAction(ActionEvent actionEvent) {
    }
}