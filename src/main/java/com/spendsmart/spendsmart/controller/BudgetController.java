
package com.spendsmart.spendsmart.controller;

import com.spendsmart.spendsmart.dto.BudgetResponse;
import com.spendsmart.spendsmart.entity.Budget;
import com.spendsmart.spendsmart.service.BudgetService;

import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/budgets")
@Validated
public class BudgetController {

    private final BudgetService budgetService;

    // Constructor Injection
    public BudgetController(BudgetService budgetService) {
        this.budgetService = budgetService;
    }

    // POST: Create or update monthly budget
    @PostMapping
    public Budget setBudget(@Valid @RequestBody Budget budget) {
        return budgetService.setBudget(budget);
    }

    // GET: View monthly budget
    @GetMapping
    public Budget getBudget(
            @RequestParam int year,
            @RequestParam int month) {

        return budgetService.getBudget(year, month);
    }

    // GET: View budget summary
    @GetMapping("/summary")
    public BudgetResponse getBudgetSummary(
            @RequestParam int year,
            @RequestParam int month) {

        return budgetService.getBudgetSummary(year, month);
    }
}
