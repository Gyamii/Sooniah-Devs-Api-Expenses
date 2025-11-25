package com.example.Springpro3.controller;

import com.example.Springpro3.Expense;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/expense")
public class ExpenseController {
    @PostMapping
    public String addExpense(@RequestBody Expense expense){
return "Expense added: " + expense.getTitle();
    }

    @GetMapping
    public String getAllExpenses(){
        return "All expenses return";
    }

    @GetMapping("/user/{userId}")
        public String getExpensesByUser(@PathVariable Long userId){
        return "Expenses for user: " + userId;
        }

    @GetMapping("/category/{categoryId}")
    public String getExpensesByCategory(@PathVariable Long categoryId){
        return "Expenses for category: " + categoryId;
    }

    @DeleteMapping("/{id}")
    public String deleteExpense(@PathVariable Long id){
        return "Expense deleted: " + id;
    }


}
