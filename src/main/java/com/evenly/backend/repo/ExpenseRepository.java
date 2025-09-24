package com.evenly.backend.repo;

import com.evenly.backend.model.Expense;
import com.evenly.backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    List<Expense> findByCreatedByOrderByCreatedAtDesc(User user);
}


