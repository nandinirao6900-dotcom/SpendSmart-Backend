
package com.spendsmart.spendsmart.service;

import com.spendsmart.spendsmart.dto.DashboardResponse;
import com.spendsmart.spendsmart.entity.Expense;
import com.spendsmart.spendsmart.entity.User;
import com.spendsmart.spendsmart.repository.ExpenseRepository;
import com.spendsmart.spendsmart.repository.UserRepository;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final UserRepository userRepository;

    // Constructor Injection
    public ExpenseService(
            ExpenseRepository expenseRepository,
            UserRepository userRepository) {

        this.expenseRepository = expenseRepository;
        this.userRepository = userRepository;
    }

    // Get the currently logged-in user
    private User getCurrentUser() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null ||
                !authentication.isAuthenticated() ||
                !(authentication.getPrincipal() instanceof String)) {

            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "User is not authenticated"
            );
        }

        String email = authentication.getName();

        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED,
                        "User not found"
                ));
    }

    // Add a new expense
    public Expense addExpense(Expense expense) {

        User user = getCurrentUser();

        expense.setUser(user);

        return expenseRepository.save(expense);
    }

    // Get all expenses belonging to the logged-in user
    public List<Expense> getAllExpenses() {

        User user = getCurrentUser();

        return expenseRepository.findByUser(user);
    }

    // Update an existing expense
    public Expense updateExpense(Long id, Expense updatedExpense) {

        User user = getCurrentUser();

        Expense existingExpense =
                expenseRepository.findByIdAndUser(id, user)
                        .orElseThrow(() -> new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Expense not found"
                        ));

        existingExpense.setTitle(updatedExpense.getTitle());
        existingExpense.setAmount(updatedExpense.getAmount());
        existingExpense.setCategory(updatedExpense.getCategory());
        existingExpense.setDate(updatedExpense.getDate());

        return expenseRepository.save(existingExpense);
    }

    // Delete an expense
    public void deleteExpense(Long id) {

        User user = getCurrentUser();

        Expense expense =
                expenseRepository.findByIdAndUser(id, user)
                        .orElseThrow(() -> new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Expense not found"
                        ));

        expenseRepository.delete(expense);
    }

    // Get expenses for a particular month
    private List<Expense> getExpensesForMonth(int year, int month) {

        User user = getCurrentUser();

        LocalDate startDate = LocalDate.of(year, month, 1);

        LocalDate endDate = startDate.withDayOfMonth(
                startDate.lengthOfMonth()
        );

        return expenseRepository.findByUserAndDateBetween(
                user,
                startDate,
                endDate
        );
    }

    // Calculate monthly total
    public double getMonthlyTotal(int year, int month) {

        List<Expense> expenses = getExpensesForMonth(year, month);

        double total = 0;

        for (Expense expense : expenses) {
            total += expense.getAmount();
        }

        return total;
    }

    // Count monthly expenses
    public int getMonthlyExpenseCount(int year, int month) {

        List<Expense> expenses = getExpensesForMonth(year, month);

        return expenses.size();
    }

    // Calculate monthly average
    public double getMonthlyAverage(int year, int month) {

        double total = getMonthlyTotal(year, month);

        int count = getMonthlyExpenseCount(year, month);

        if (count == 0) {
            return 0;
        }

        return total / count;
    }

    // Calculate category-wise expenses
    public Map<String, Double> getCategoryWiseExpenses(
            int year, int month) {

        List<Expense> expenses = getExpensesForMonth(year, month);

        Map<String, Double> categoryTotals = new HashMap<>();

        for (Expense expense : expenses) {

            String category = expense.getCategory();

            double amount = expense.getAmount();

            categoryTotals.put(
                    category,
                    categoryTotals.getOrDefault(category, 0.0) + amount
            );
        }

        return categoryTotals;
    }

    // Generate monthly dashboard
    public DashboardResponse getDashboard(int year, int month) {

        double total = getMonthlyTotal(year, month);

        int count = getMonthlyExpenseCount(year, month);

        double average = getMonthlyAverage(year, month);

        Map<String, Double> categoryBreakdown =
                getCategoryWiseExpenses(year, month);

        return new DashboardResponse(
                year,
                month,
                total,
                count,
                average,
                categoryBreakdown
        );
    }
}
