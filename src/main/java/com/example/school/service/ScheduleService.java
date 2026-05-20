package com.example.school.service;

import com.example.school.dto.ScheduleEntryDto;
import com.example.school.exception.ResourceNotFoundException;
import com.example.school.repository.ScheduleEntryRepository;
import com.example.school.repository.SchoolClassRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ScheduleService {

    private final ScheduleEntryRepository scheduleEntryRepository;
    private final SchoolClassRepository schoolClassRepository;
    private final EntityMapper mapper;

    public List<ScheduleEntryDto> getScheduleForClassOnDate(Long classId, LocalDate date) {
        // 1. Проверяем что класс вообще существует
        if (!schoolClassRepository.existsById(classId)) {
            throw new ResourceNotFoundException("Class not found: id=" + classId);
        }

        // 2. Из даты вытаскиваем день недели
        DayOfWeek dayOfWeek = date.getDayOfWeek();

        // 3. Дёргаем репозиторий и маппим в DTO
        return scheduleEntryRepository
                .findByClassAndDayOfWeek(classId, dayOfWeek)
                .stream()
                .map(mapper::toDto)
                .toList();
    }
}