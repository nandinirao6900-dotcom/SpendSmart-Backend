
package com.spendsmart.spendsmart.service;

import com.spendsmart.spendsmart.dto.BudgetResponse;
import com.spendsmart.spendsmart.entity.Budget;
import com.spendsmart.spendsmart.entity.User;
import com.spendsmart.spendsmart.repository.BudgetRepository;
import com.spendsmart.spendsmart.repository.UserRepository;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class BudgetService {

    private final BudgetRepository budgetRepository;
    private final UserRepository userRepository;
    private final ExpenseService expenseService;

    // Constructor Injection
    public BudgetService(
            BudgetRepository budgetRepository,
            UserRepository userRepository,
            ExpenseService expenseService) {

        this.budgetRepository = budgetRepository;
        this.userRepository = userRepository;
        this.expenseService = expenseService;
    }

    // Get currently logged-in user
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
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.UNAUTHORIZED,
                                "User not found"
                        ));
    }

    // Create or update monthly budget
    public Budget setBudget(Budget budget) {

        User user = getCurrentUser();

        Budget existingBudget = budgetRepository
                .findByUserAndYearAndMonth(
                        user,
                        budget.getYear(),
                        budget.getMonth()
                )
                .orElse(null);

        if (existingBudget != null) {

            existingBudget.setAmount(budget.getAmount());

            return budgetRepository.save(existingBudget);
        }

        budget.setUser(user);

        return budgetRepository.save(budget);
    }

    // Get monthly budget
    public Budget getBudget(int year, int month) {

        User user = getCurrentUser();

        return budgetRepository
                .findByUserAndYearAndMonth(user, year, month)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Budget not found"
                        ));
    }

    // Calculate budget summary and generate alerts
    public BudgetResponse getBudgetSummary(int year, int month) {

        Budget budget = getBudget(year, month);

        double totalExpenses =
                expenseService.getMonthlyTotal(year, month);

        double remainingBudget =
                budget.getAmount() - totalExpenses;

        double percentage =
                (totalExpenses / budget.getAmount()) * 100;

        boolean budgetExceeded =
                totalExpenses > budget.getAmount();

        // Generate budget alert message
        String alertMessage;

        if (percentage >= 100) {

            alertMessage =
                    "Alert! You have exceeded your monthly budget.";

        } else if (percentage >= 80) {

            alertMessage =
                    "Warning! You have used 80% or more of your budget.";

        } else if (percentage >= 50) {

            alertMessage =
                    "You have used 50% or more of your budget. Keep tracking your spending.";

        } else {

            alertMessage =
                    "You're doing great! Your spending is within budget.";
        }

        return new BudgetResponse(
                budget.getAmount(),
                totalExpenses,
                remainingBudget,
                percentage,
                budgetExceeded,
                alertMessage
        );
    }
}
