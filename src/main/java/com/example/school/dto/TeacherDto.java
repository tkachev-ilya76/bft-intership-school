package com.example.school.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@AllArgsConstructor
public class TeacherDto {
    private Long id;
    private String lastName;
    private String firstName;
    private String middleName;
    private String fullName;  // удобное склеенное ФИО
}