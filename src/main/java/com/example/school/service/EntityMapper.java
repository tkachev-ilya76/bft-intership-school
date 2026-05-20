package com.example.school.service;

import com.example.school.dto.ScheduleEntryDto;
import com.example.school.dto.SchoolClassDto;
import com.example.school.dto.TeacherDto;
import com.example.school.entity.ScheduleEntry;
import com.example.school.entity.SchoolClass;
import com.example.school.entity.Teacher;
import org.springframework.stereotype.Component;

@Component
public class EntityMapper {

    public TeacherDto toDto(Teacher teacher) {
        return TeacherDto.builder()
                .id(teacher.getId())
                .lastName(teacher.getLastName())
                .firstName(teacher.getFirstName())
                .middleName(teacher.getMiddleName())
                .fullName(buildFullName(teacher))
                .build();
    }

    public SchoolClassDto toDto(SchoolClass schoolClass) {
        return SchoolClassDto.builder()
                .id(schoolClass.getId())
                .name(schoolClass.getName())
                .build();
    }

    public ScheduleEntryDto toDto(ScheduleEntry entry) {
        return ScheduleEntryDto.builder()
                .id(entry.getId())
                .subject(entry.getSubject())
                .teacherFullName(buildFullName(entry.getTeacher()))
                .startTime(entry.getStartTime())
                .endTime(entry.getEndTime())
                .classroom(entry.getClassroom())
                .build();
    }

    private String buildFullName(Teacher t) {
        StringBuilder sb = new StringBuilder(t.getLastName())
                .append(' ').append(t.getFirstName());
        if (t.getMiddleName() != null && !t.getMiddleName().isBlank()) {
            sb.append(' ').append(t.getMiddleName());
        }
        return sb.toString();
    }
}