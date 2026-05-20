package com.example.school.entity;

import lombok.*;
import jakarta.persistence.*;

@Entity
@Table(name = "classes")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class SchoolClass {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;  // "9А", "10Б" и т.д.
}