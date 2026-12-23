

package com.spendsmart.spendsmart.dto;

public class BudgetResponse {

    private double budgetAmount;
    private double totalExpenses;
    private double remainingBudget;
    private double budgetUsedPercentage;
    private boolean budgetExceeded;
    private String alertMessage;

    // Default constructor
    public BudgetResponse() {
    }

    // Parameterized constructor
    public BudgetResponse(
            double budgetAmount,
            double totalExpenses,
            double remainingBudget,
            double budgetUsedPercentage,
            boolean budgetExceeded,
            String alertMessage) {

        this.budgetAmount = budgetAmount;
        this.totalExpenses = totalExpenses;
        this.remainingBudget = remainingBudget;
        this.budgetUsedPercentage = budgetUsedPercentage;
        this.budgetExceeded = budgetExceeded;
        this.alertMessage = alertMessage;
    }

    public double getBudgetAmount() {
        return budgetAmount;
    }

    public double getTotalExpenses() {
        return totalExpenses;
    }

    public double getRemainingBudget() {
        return remainingBudget;
    }

    public double getBudgetUsedPercentage() {
        return budgetUsedPercentage;
    }

    public boolean isBudgetExceeded() {
        return budgetExceeded;
    }

    public String getAlertMessage() {
        return alertMessage;
    }
}
