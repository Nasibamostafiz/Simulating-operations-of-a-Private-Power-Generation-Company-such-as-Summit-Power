package com.example.rafia_2311072;

import java.io.Serializable;

public class controlplantbudgetandexpenses extends  PlantManager implements Serializable{
    private final int budgetID;
    private float allocatedAmount;
    private float expenses;

    public controlplantbudgetandexpenses(int managerID, String name, String department, int budgetID, float allocatedAmount, float expenses) {
        super(managerID, name, department);
        this.budgetID = budgetID;
        this.allocatedAmount = allocatedAmount;
        this.expenses = expenses;
    }

    public int getBudgetID() {
        return budgetID;
    }

    public float getAllocatedAmount() {
        return allocatedAmount;
    }

    public float getExpenses() {
        return expenses;
    }

    public void setAllocatedAmount(float allocatedAmount) {
        this.allocatedAmount = allocatedAmount;
    }

    public void setExpenses(float expenses) {
        this.expenses = expenses;
    }

    @Override
    public String toString() {
        return "controlplantbudgetandexpenses{" +
                "budgetID=" + budgetID +
                ", allocatedAmount=" + allocatedAmount +
                ", expenses=" + expenses +
                '}';
    }
}
