package com.hms.demo.models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Builder
@Table(name = "bills")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Bill {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private long patientId;
    private int age;
    private double amount;
    private String status;

}
