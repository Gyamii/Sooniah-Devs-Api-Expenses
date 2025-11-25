package com.example.Springpro3.repository;


import com.example.Springpro3.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

}
