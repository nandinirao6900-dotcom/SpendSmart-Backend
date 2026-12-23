
package com.spendsmart.spendsmart.repository;

import com.spendsmart.spendsmart.entity.Budget;
import com.spendsmart.spendsmart.entity.User;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.List;

public interface BudgetRepository extends JpaRepository<Budget, Long> {

    // Find a particular user's budget for a month
    Optional<Budget> findByUserAndYearAndMonth(
            User user,
            Integer year,
            Integer month
    );

    // Find all budgets belonging to a particular user
    List<Budget> findByUser(User user);
}
