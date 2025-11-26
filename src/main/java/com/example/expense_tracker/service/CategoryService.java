package com.example.expense_tracker.service;

import com.example.expense_tracker.model.Category;
import com.example.expense_tracker.model.Expense;

import java.util.List;
import java.util.Map;

public interface CategoryService {
    Category createCategory(Category category);
    Category updateCategory(Long id, Category category);
    void deleteCategory(Long id);
    Category getCategoryById(Long id);
    List<Category> getAllCategories();

    // extra
    List<Expense> getExpensesByCategory(Long categoryId);
    List<Map<String,Object>> getCategoriesWithCount();
}
