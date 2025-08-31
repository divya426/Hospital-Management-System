package com.hms.demo.models;

import jakarta.persistence.*;
import lombok.*;


@Entity
@Builder
@Table(name = "doctors")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Doctor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private int age;
    private String specialization;
    private String address;
    private String phoneNumber;
}
