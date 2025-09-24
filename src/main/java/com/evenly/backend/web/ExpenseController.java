package com.evenly.backend.web;

import com.evenly.backend.model.Expense;
import com.evenly.backend.model.User;
import com.evenly.backend.repo.ExpenseRepository;
import com.evenly.backend.repo.UserRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {
    private final ExpenseRepository expenseRepository;
    private final UserRepository userRepository;

    public ExpenseController(ExpenseRepository expenseRepository, UserRepository userRepository) {
        this.expenseRepository = expenseRepository;
        this.userRepository = userRepository;
    }

    public record CreateExpenseRequest(@NotBlank String description, @NotNull BigDecimal amount, @NotNull Long userId) {}

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody CreateExpenseRequest req) {
        Optional<User> userOpt = userRepository.findById(req.userId());
        if (userOpt.isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("error", "User not found"));
        }
        Expense e = new Expense();
        e.setDescription(req.description());
        e.setAmount(req.amount());
        e.setCreatedBy(userOpt.get());
        expenseRepository.save(e);
        return ResponseEntity.ok(e);
    }

    @GetMapping("/by-user/{userId}")
    public ResponseEntity<List<Expense>> byUser(@PathVariable Long userId) {
        return userRepository.findById(userId)
                .map(u -> ResponseEntity.ok(expenseRepository.findByCreatedByOrderByCreatedAtDesc(u)))
                .orElseGet(() -> ResponseEntity.badRequest().build());
    }
}


