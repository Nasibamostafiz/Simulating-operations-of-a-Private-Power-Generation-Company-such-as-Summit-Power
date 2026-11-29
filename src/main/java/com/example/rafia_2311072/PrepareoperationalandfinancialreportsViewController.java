package com.example.rafia_2311072;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class PrepareoperationalandfinancialreportsViewController
{
    @javafx.fxml.FXML
    private TextField reportIDTextField;
    @javafx.fxml.FXML
    private TableColumn<Prepareoperationalandfinancialreports,String> reportTypeCol;
    @javafx.fxml.FXML
    private TableView<Prepareoperationalandfinancialreports> reportTableView;
    @javafx.fxml.FXML
    private TextField operationalExpensesTextField;
    @javafx.fxml.FXML
    private TextField totalRevenueTextField;
    @javafx.fxml.FXML
    private TableColumn<Prepareoperationalandfinancialreports,String> reportTitleCol;
    @javafx.fxml.FXML
    private Label statusLabel;
    @javafx.fxml.FXML
    private TableColumn<Prepareoperationalandfinancialreports,Integer> reportIDCol;
    @javafx.fxml.FXML
    private TableColumn<Prepareoperationalandfinancialreports,Double> operationalExpensesCol;
    @javafx.fxml.FXML
    private TableColumn<Prepareoperationalandfinancialreports,Double> totalRevenueCol;
    @javafx.fxml.FXML
    private TextField reportTitleTextField;
    @javafx.fxml.FXML
    private TableColumn<Prepareoperationalandfinancialreports,String> approvalStatusCol;
    @javafx.fxml.FXML
    private ComboBox<String> reportTypeComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> approvalStatusComboBox;

    ObservableList<Prepareoperationalandfinancialreports> reportList= FXCollections.observableArrayList();

    @javafx.fxml.FXML
    public void initialize() {
        reportTypeComboBox.getItems().addAll("Operational", "Financial", "Quarterly");
        approvalStatusComboBox.getItems().addAll("Pending", "Approved", "Rejected");

        reportIDCol.setCellValueFactory(new PropertyValueFactory<>("reportID"));
        reportTitleCol.setCellValueFactory(new PropertyValueFactory<>("reportTitle"));
        reportTypeCol.setCellValueFactory(new PropertyValueFactory<>("reportType"));
        totalRevenueCol.setCellValueFactory(new PropertyValueFactory<>("totalRevenue"));
        operationalExpensesCol.setCellValueFactory(new PropertyValueFactory<>("operationalExpenses"));
        approvalStatusCol.setCellValueFactory(new PropertyValueFactory<>("approvalStatus"));

        reportTableView.setItems(reportList);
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
    public void AddReportButtonOA(ActionEvent actionEvent) {
    }
}