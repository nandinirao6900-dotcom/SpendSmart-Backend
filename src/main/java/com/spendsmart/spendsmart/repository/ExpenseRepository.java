
package com.spendsmart.spendsmart.repository;

import com.spendsmart.spendsmart.entity.Expense;
import com.spendsmart.spendsmart.entity.User;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    // Find expenses belonging to a particular user
    List<Expense> findByUser(User user);

    // Find one expense belonging to a particular user
    Optional<Expense> findByIdAndUser(Long id, User user);

    // Find expenses between two dates for a particular user
    List<Expense> findByUserAndDateBetween(
            User user,
            LocalDate startDate,
            LocalDate endDate
    );
}
