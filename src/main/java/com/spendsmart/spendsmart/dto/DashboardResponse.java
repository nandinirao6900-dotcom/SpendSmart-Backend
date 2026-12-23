
package com.spendsmart.spendsmart.dto;

import java.util.Map;

public class DashboardResponse {

    private int year;
    private int month;

    private double totalExpenses;
    private int expenseCount;
    private double averageExpense;

    private Map<String, Double> categoryBreakdown;

    public DashboardResponse() {
    }

    public DashboardResponse(
            int year,
            int month,
            double totalExpenses,
            int expenseCount,
            double averageExpense,
            Map<String, Double> categoryBreakdown) {

        this.year = year;
        this.month = month;
        this.totalExpenses = totalExpenses;
        this.expenseCount = expenseCount;
        this.averageExpense = averageExpense;
        this.categoryBreakdown = categoryBreakdown;
    }

    public int getYear() {
        return year;
    }

    public int getMonth() {
        return month;
    }

    public double getTotalExpenses() {
        return totalExpenses;
    }

    public int getExpenseCount() {
        return expenseCount;
    }

    public double getAverageExpense() {
        return averageExpense;
    }

    public Map<String, Double> getCategoryBreakdown() {
        return categoryBreakdown;
    }
}
