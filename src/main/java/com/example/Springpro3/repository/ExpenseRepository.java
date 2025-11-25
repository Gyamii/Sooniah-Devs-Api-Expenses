package com.example.Springpro3.repository;

import com.example.Springpro3.Expense;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense,Long>{
    List<Expense> findByUserId(Long userId);
    List<Expense>CategoryId(Long categoryId);
}
