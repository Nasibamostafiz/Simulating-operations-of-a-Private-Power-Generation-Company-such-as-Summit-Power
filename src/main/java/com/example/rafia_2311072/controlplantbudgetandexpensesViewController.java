package com.example.rafia_2311072;

import javafx.beans.Observable;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class controlplantbudgetandexpensesViewController
{
    @javafx.fxml.FXML
    private TableColumn<controlplantbudgetandexpenses,Integer> budgetIdColumn;
    @javafx.fxml.FXML
    private TextField budgetIdTextField;
    @javafx.fxml.FXML
    private TableColumn<controlplantbudgetandexpenses,Float> expensesColumn;
    @javafx.fxml.FXML
    private TableColumn<controlplantbudgetandexpenses,Float> allocatedAmountColumn;
    @javafx.fxml.FXML
    private Label statusMessageLabel;
    @javafx.fxml.FXML
    private TextField expensesTextField;
    @javafx.fxml.FXML
    private TextField allocatedAmountTextField;
    @javafx.fxml.FXML
    private TableView<controlplantbudgetandexpenses> budgetTableView;
    @javafx.fxml.FXML
    private Label remainingBalanceLabel;

ObservableList<controlplantbudgetandexpenses>budgetList= FXCollections.observableArrayList();

    @javafx.fxml.FXML
    public void initialize() {
        budgetIdColumn.setCellValueFactory(new PropertyValueFactory<>("budgetID"));
        allocatedAmountColumn.setCellValueFactory(new PropertyValueFactory<>("allocatedAmount"));
        expensesColumn.setCellValueFactory(new PropertyValueFactory<>("expenses"));
        budgetTableView.setItems(budgetList);
    }


    @javafx.fxml.FXML
    public void ClearFieldsButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void UpdateBudgetButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void AddBudgetButtonOA(ActionEvent actionEvent) {
    }
}