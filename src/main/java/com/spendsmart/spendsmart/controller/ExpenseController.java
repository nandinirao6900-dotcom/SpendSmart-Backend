
package com.spendsmart.spendsmart.controller;

import com.spendsmart.spendsmart.entity.Expense;
import com.spendsmart.spendsmart.service.ExpenseService;

import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;
import jakarta.validation.Valid;
import com.spendsmart.spendsmart.dto.DashboardResponse;
import java.util.List;
import java.util.Map;
@RestController
@RequestMapping("/api/expenses")
@Validated
public class ExpenseController {

    private final ExpenseService expenseService;

    // Constructor Injection
    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    // GET: View all expenses
    @GetMapping
    public List<Expense> getAllExpenses() {
        return expenseService.getAllExpenses();
    }

    // POST: Add a new expense
    @PostMapping
    public Expense addExpense(@Valid @RequestBody Expense expense) {
        return expenseService.addExpense(expense);
    }

    // PUT: Update an existing expense
    @PutMapping("/{id}")
    public Expense updateExpense(
            @PathVariable Long id,
            @Valid @RequestBody Expense updatedExpense) {

        return expenseService.updateExpense(id, updatedExpense);
    }

    // DELETE: Delete an expense
    @DeleteMapping("/{id}")
    public String deleteExpense(@PathVariable Long id) {
        expenseService.deleteExpense(id);
        return "Expense deleted successfully!";
    }


    // GET: Calculate monthly expense total
@GetMapping("/monthly-total")
public double getMonthlyTotal(
        @RequestParam int year,
        @RequestParam int month) {

    return expenseService.getMonthlyTotal(year, month);
}

// GET: Count expenses for a particular month
@GetMapping("/monthly-count")
public int getMonthlyExpenseCount(
        @RequestParam int year,
        @RequestParam int month) {

    return expenseService.getMonthlyExpenseCount(year, month);
}
// GET: Calculate average expense for a particular month
@GetMapping("/monthly-average")
public double getMonthlyAverage(
        @RequestParam int year,
        @RequestParam int month) {

    return expenseService.getMonthlyAverage(year, month);
}
// GET: View category-wise expenses for a particular month
@GetMapping("/category-breakdown")
public Map<String, Double> getCategoryWiseExpenses(
        @RequestParam int year,
        @RequestParam int month) {

    return expenseService.getCategoryWiseExpenses(year, month);
}
// GET: View complete monthly dashboard
@GetMapping("/dashboard")
public DashboardResponse getDashboard(
        @RequestParam int year,
        @RequestParam int month) {

    return expenseService.getDashboard(year, month);
}
}
