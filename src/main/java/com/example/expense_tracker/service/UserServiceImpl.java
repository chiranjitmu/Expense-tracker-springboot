package com.example.expense_tracker.service;

import com.example.expense_tracker.exception.NotFoundException;
import com.example.expense_tracker.model.Expense;
import com.example.expense_tracker.model.User;
import com.example.expense_tracker.repository.ExpenseRepository;
import com.example.expense_tracker.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepo;
    private final ExpenseRepository expenseRepo;

    public UserServiceImpl(UserRepository userRepo, ExpenseRepository expenseRepo) {
        this.userRepo = userRepo;
        this.expenseRepo = expenseRepo;
    }

    @Override
    public User createUser(User user) {
        return userRepo.save(user);
    }

    @Override
    public User updateUser(Long id, User user) {
        User existing = userRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found"));
        existing.setName(user.getName());
        existing.setEmail(user.getEmail());
        return userRepo.save(existing);
    }

    @Override
    public void deleteUser(Long id) {
        userRepo.deleteById(id);
    }

    @Override
    public User getUserById(Long id) {
        return userRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found"));
    }

    @Override
    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    @Override
    public List<Expense> getUserExpenses(Long userId) {
        return expenseRepo.findByUserId(userId);
    }

    @Override
    public Map<String, Object> getUserSummary(Long userId) {
        List<Expense> expenses = expenseRepo.findByUserId(userId);
        double total = expenses.stream().mapToDouble(Expense::getAmount).sum();
        Map<String,Object> summary = new HashMap<>();
        summary.put("totalSpent", total);
        summary.put("expenseCount", expenses.size());
        return summary;
    }
}
