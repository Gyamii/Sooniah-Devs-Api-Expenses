package com.example.Springpro3.controller;

import com.example.Springpro3.User;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserContoller {
    @PostMapping("/register")
    public String registerUser(@RequestBody User user){
        return "User registered: " +  user.getUsername();
    }

    @PostMapping("/login")
    public String loginUser(@RequestBody User user){
        return "Loggen in: " + user.getUsername();
    }

    @GetMapping("/{id}")
    public String getUser(@PathVariable Long id){
        return "User info for ID: " + id;
    }
}
