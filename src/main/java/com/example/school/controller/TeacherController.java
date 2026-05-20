package com.example.school.controller;

import com.example.school.dto.TeacherDto;
import com.example.school.service.TeacherService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/teachers")
@RequiredArgsConstructor
@Tag(name = "Teachers", description = "Управление преподавателями")
public class TeacherController {

    private final TeacherService teacherService;

    @GetMapping
    @Operation(summary = "Получить список всех преподавателей (с пагинацией)")
    public Page<TeacherDto> getAllTeachers(
            @PageableDefault(size = 20, sort = "lastName", direction = Sort.Direction.ASC)
            Pageable pageable
    ) {
        return teacherService.findAll(pageable);
    }
}