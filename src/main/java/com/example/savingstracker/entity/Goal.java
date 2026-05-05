package com.example.savingstracker.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "goals")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Goal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String goalTitle;
    private Double targetAmount;
    private Double perDayExpense;
    private LocalDate deadline;
    private Double moneySaved;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
