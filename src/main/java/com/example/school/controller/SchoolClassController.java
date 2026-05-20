package com.example.school.controller;

import com.example.school.dto.ScheduleEntryDto;
import com.example.school.dto.SchoolClassDto;
import com.example.school.service.ScheduleService;
import com.example.school.service.SchoolClassService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/classes")
@RequiredArgsConstructor
@Validated
@Tag(name = "Classes", description = "Управление классами и расписанием")
public class SchoolClassController {

    private final SchoolClassService schoolClassService;
    private final ScheduleService scheduleService;

    @GetMapping
    @Operation(summary = "Получить список всех классов (с пагинацией)")
    public Page<SchoolClassDto> getAllClasses(
            @PageableDefault(size = 20, sort = "name", direction = Sort.Direction.ASC)
            Pageable pageable
    ) {
        return schoolClassService.findAll(pageable);
    }

    @GetMapping("/{id}/schedule")
    @Operation(summary = "Получить расписание класса на дату",
            description = "Расписание определяется по дню недели указанной даты")
    public List<ScheduleEntryDto> getSchedule(
            @PathVariable
            @Positive(message = "ID класса должен быть положительным числом")
            @Parameter(description = "ID класса", example = "1")
            Long id,
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            @Parameter(description = "Дата в формате YYYY-MM-DD", example = "2024-01-15")
            LocalDate date
    ) {
        return scheduleService.getScheduleForClassOnDate(id, date);
    }
}