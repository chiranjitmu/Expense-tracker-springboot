package com.example.expense_tracker.service;

import com.example.expense_tracker.model.Expense;

import java.time.LocalDate;
import java.util.List;

public interface ExpenseService {
    Expense createExpense(Expense expense);
    Expense updateExpense(Long id, Expense expense);
    void deleteExpense(Long id);
    Expense getExpenseById(Long id);
    List<Expense> getAllExpenses();

    // extra
    List<Expense> getExpensesByCategory(Long categoryId);
    List<Expense> getExpensesBetweenDates(LocalDate start, LocalDate end);
}
