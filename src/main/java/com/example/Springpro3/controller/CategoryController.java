package com.example.Springpro3.controller;

import com.example.Springpro3.Category;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/categories")
public class CategoryController {
    @PostMapping
    public String createCategory(@RequestBody Category category){
        return "Category created: " + category.getName();
    }
    @GetMapping
    public String getAllCategories(){
        return "All categories returned";
    }

    @DeleteMapping("/{id}"){
        public String deleteCategory(@PathVariable Long id){
            return "Category deleted: " + id;
    }

}
