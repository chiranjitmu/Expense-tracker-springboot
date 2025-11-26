package com.example.expense_tracker.controller;

import com.example.expense_tracker.model.Expense;
import com.example.expense_tracker.service.ExpenseService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;


import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

    private final ExpenseService service;

    public ExpenseController(ExpenseService service){
        this.service = service;
    }

    @PostMapping
    public Expense create(@RequestBody Expense e){ return service.createExpense(e);}
    @GetMapping
    public List<Expense> getAll(){ return service.getAllExpenses();}
    @GetMapping("/{id}")
    public Expense getById(@PathVariable Long id){ return service.getExpenseById(id);}
    @PutMapping("/{id}")
    public Expense update(@PathVariable Long id, @RequestBody Expense e){ return service.updateExpense(id,e);}
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){ service.deleteExpense(id);}

    // Extra APIs
    @GetMapping("/by-category/{categoryId}")
    public List<Expense> byCategory(@PathVariable Long categoryId){
        return service.getExpensesByCategory(categoryId);
    }

    @GetMapping("/date-range")
    public List<Expense> betweenDates(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
                                      @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end){
        return service.getExpensesBetweenDates(start,end);
    }
}
