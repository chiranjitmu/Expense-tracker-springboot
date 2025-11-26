package com.example.expense_tracker.controller;

import com.example.expense_tracker.model.Category;
import com.example.expense_tracker.model.Expense;
import com.example.expense_tracker.service.CategoryService;
import org.springframework.web.bind.annotation.*;


import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryService service;

    public CategoryController(CategoryService service){
        this.service = service;
    }

    @PostMapping
    public Category create(@RequestBody Category c){ return service.createCategory(c);}
    @GetMapping
    public List<Category> getAll(){ return service.getAllCategories();}
    @GetMapping("/{id}")
    public Category getById(@PathVariable Long id){ return service.getCategoryById(id);}
    @PutMapping("/{id}")
    public Category update(@PathVariable Long id, @RequestBody Category c){ return service.updateCategory(id,c);}
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){ service.deleteCategory(id);}

    // Extra APIs
    @GetMapping("/{id}/expenses")
    public List<Expense> getExpenses(@PathVariable Long id){
        return service.getExpensesByCategory(id);
    }

    @GetMapping("/with-count")
    public List<Map<String,Object>> getCategoriesWithCount(){
        return service.getCategoriesWithCount();
    }
}
