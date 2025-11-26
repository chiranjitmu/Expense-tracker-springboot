package com.example.expense_tracker.service;

import com.example.expense_tracker.model.User;
import com.example.expense_tracker.model.Expense;

import java.util.List;
import java.util.Map;

public interface UserService {
    User createUser(User user);
    User updateUser(Long id, User user);
    void deleteUser(Long id);
    User getUserById(Long id);
    List<User> getAllUsers();

    // extra
    List<Expense> getUserExpenses(Long userId);
    Map<String, Object> getUserSummary(Long userId);
}
