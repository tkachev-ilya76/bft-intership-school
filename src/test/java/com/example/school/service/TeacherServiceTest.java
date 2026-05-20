package com.example.school.service;

import com.example.school.dto.TeacherDto;
import com.example.school.entity.Teacher;
import com.example.school.repository.TeacherRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("TeacherService")
class TeacherServiceTest {

    @Mock
    private TeacherRepository teacherRepository;

    @Mock
    private EntityMapper mapper;

    @InjectMocks
    private TeacherService teacherService;

    @Test
    @DisplayName("Возвращает страницу преподавателей, преобразованных в DTO")
    void shouldReturnPageOfTeacherDtos() {
        // given
        Pageable pageable = PageRequest.of(0, 10);

        Teacher t1 = Teacher.builder()
                .id(1L).lastName("Иванов").firstName("Пётр").middleName("Сергеевич")
                .build();
        Teacher t2 = Teacher.builder()
                .id(2L).lastName("Петрова").firstName("Мария").middleName(null)
                .build();

        TeacherDto dto1 = TeacherDto.builder()
                .id(1L).lastName("Иванов").firstName("Пётр").middleName("Сергеевич")
                .fullName("Иванов Пётр Сергеевич")
                .build();
        TeacherDto dto2 = TeacherDto.builder()
                .id(2L).lastName("Петрова").firstName("Мария").middleName(null)
                .fullName("Петрова Мария")
                .build();

        Page<Teacher> page = new PageImpl<>(List.of(t1, t2), pageable, 2);
        when(teacherRepository.findAll(pageable)).thenReturn(page);
        when(mapper.toDto(t1)).thenReturn(dto1);
        when(mapper.toDto(t2)).thenReturn(dto2);

        // when
        Page<TeacherDto> result = teacherService.findAll(pageable);

        // then
        assertThat(result.getTotalElements()).isEqualTo(2);
        assertThat(result.getContent()).hasSize(2);
        assertThat(result.getContent().get(0).getFullName()).isEqualTo("Иванов Пётр Сергеевич");
        assertThat(result.getContent().get(1).getFullName()).isEqualTo("Петрова Мария");

        verify(teacherRepository).findAll(pageable);
    }

    @Test
    @DisplayName("Возвращает пустую страницу, если преподавателей нет")
    void shouldReturnEmptyPageWhenNoTeachers() {
        // given
        Pageable pageable = PageRequest.of(0, 10);
        when(teacherRepository.findAll(pageable))
                .thenReturn(new PageImpl<>(List.of(), pageable, 0));

        // when
        Page<TeacherDto> result = teacherService.findAll(pageable);

        // then
        assertThat(result.getContent()).isEmpty();
        assertThat(result.getTotalElements()).isZero();
    }
}