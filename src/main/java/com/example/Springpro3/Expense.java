package com.example.Springpro3;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
@Getter
@Setter
@Entity
public class Expense {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private double amount ;
    private LocalDate date;
    private String notes;

    @ManyToOne
    private User user;

    @ManyToOne
    private Category category;


}
