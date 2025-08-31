package com.hms.demo.models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Builder
@Table(name = "patients")
@AllArgsConstructor
@NoArgsConstructor
@Getter@Setter
public class Patient {
     @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private int age;
    private String gender;
    private String address;
    private String phoneNumber;
}
