package com.example.expense_tracker.service;

import com.example.expense_tracker.exception.NotFoundException;
import com.example.expense_tracker.model.Category;
import com.example.expense_tracker.model.Expense;
import com.example.expense_tracker.repository.CategoryRepository;
import com.example.expense_tracker.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepo;
    private final ExpenseRepository expenseRepo;

    public CategoryServiceImpl(CategoryRepository categoryRepo, ExpenseRepository expenseRepo) {
        this.categoryRepo = categoryRepo;
        this.expenseRepo = expenseRepo;
    }

    @Override
    public Category createCategory(Category category) {
        return categoryRepo.save(category);
    }

    @Override
    public Category updateCategory(Long id, Category category) {
        Category existing = categoryRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("Category not found"));
        existing.setName(category.getName());
        return categoryRepo.save(existing);
    }

    @Override
    public void deleteCategory(Long id) {
        categoryRepo.deleteById(id);
    }

    @Override
    public Category getCategoryById(Long id) {
        return categoryRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("Category not found"));
    }

    @Override
    public List<Category> getAllCategories() {
        return categoryRepo.findAll();
    }

    @Override
    public List<Expense> getExpensesByCategory(Long categoryId) {
        return expenseRepo.findByCategoryId(categoryId);
    }

    @Override
    public List<Map<String, Object>> getCategoriesWithCount() {
        List<Category> categories = categoryRepo.findAll();
        List<Map<String,Object>> result = new ArrayList<>();
        for(Category c : categories){
            Map<String,Object> map = new HashMap<>();
            map.put("id", c.getId());
            map.put("name", c.getName());
            long count = expenseRepo.findByCategoryId(c.getId()).size();
            map.put("expenseCount", count);
            result.add(map);
        }
        return result;
    }
}
