package com.example.expense_tracker.service;

import com.example.expense_tracker.exception.NotFoundException;
import com.example.expense_tracker.model.Expense;
import com.example.expense_tracker.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ExpenseServiceImpl implements ExpenseService {

    private final ExpenseRepository expenseRepo;

    public ExpenseServiceImpl(ExpenseRepository expenseRepo) {
        this.expenseRepo = expenseRepo;
    }

    @Override
    public Expense createExpense(Expense expense) {
        return expenseRepo.save(expense);
    }

    @Override
    public Expense updateExpense(Long id, Expense expense) {
        Expense existing = expenseRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("Expense not found"));
        existing.setTitle(expense.getTitle());
        existing.setAmount(expense.getAmount());
        existing.setDate(expense.getDate());
        existing.setDescription(expense.getDescription());
        existing.setUser(expense.getUser());
        existing.setCategory(expense.getCategory());
        return expenseRepo.save(existing);
    }

    @Override
    public void deleteExpense(Long id) {
        expenseRepo.deleteById(id);
    }

    @Override
    public Expense getExpenseById(Long id) {
        return expenseRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("Expense not found"));
    }

    @Override
    public List<Expense> getAllExpenses() {
        return expenseRepo.findAll();
    }

    @Override
    public List<Expense> getExpensesByCategory(Long categoryId) {
        return expenseRepo.findByCategoryId(categoryId);
    }

    @Override
    public List<Expense> getExpensesBetweenDates(LocalDate start, LocalDate end) {
        return expenseRepo.findByDateBetween(start, end);
    }
}
