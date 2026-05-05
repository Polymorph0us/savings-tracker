package com.example.savingstracker.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "incomes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Income {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double income;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
