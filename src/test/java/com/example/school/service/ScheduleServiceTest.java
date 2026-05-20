package com.example.school.service;

import com.example.school.dto.ScheduleEntryDto;
import com.example.school.entity.ScheduleEntry;
import com.example.school.entity.SchoolClass;
import com.example.school.entity.Teacher;
import com.example.school.exception.ResourceNotFoundException;
import com.example.school.repository.ScheduleEntryRepository;
import com.example.school.repository.SchoolClassRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("ScheduleService")
class ScheduleServiceTest {

    @Mock
    private ScheduleEntryRepository scheduleEntryRepository;

    @Mock
    private SchoolClassRepository schoolClassRepository;

    @Mock
    private EntityMapper mapper;

    @InjectMocks
    private ScheduleService scheduleService;

    private SchoolClass clazz;
    private Teacher teacher;

    @BeforeEach
    void setUp() {
        clazz = SchoolClass.builder().id(1L).name("9А").build();
        teacher = Teacher.builder()
                .id(1L).lastName("Иванов").firstName("Пётр").middleName("Сергеевич")
                .build();
    }

    @Test
    @DisplayName("Возвращает расписание на день недели заданной даты")
    void shouldReturnScheduleForDayOfWeek() {
        // given
        LocalDate monday = LocalDate.of(2024, 1, 15);  // понедельник

        ScheduleEntry entry = ScheduleEntry.builder()
                .id(10L)
                .subject("Математика")
                .dayOfWeek(DayOfWeek.MONDAY)
                .startTime(LocalTime.of(8, 30))
                .endTime(LocalTime.of(9, 15))
                .classroom("201")
                .schoolClass(clazz)
                .teacher(teacher)
                .build();

        ScheduleEntryDto dto = ScheduleEntryDto.builder()
                .id(10L)
                .subject("Математика")
                .teacherFullName("Иванов Пётр Сергеевич")
                .startTime(LocalTime.of(8, 30))
                .endTime(LocalTime.of(9, 15))
                .classroom("201")
                .build();

        when(schoolClassRepository.existsById(1L)).thenReturn(true);
        when(scheduleEntryRepository.findByClassAndDayOfWeek(1L, DayOfWeek.MONDAY))
                .thenReturn(List.of(entry));
        when(mapper.toDto(entry)).thenReturn(dto);

        // when
        List<ScheduleEntryDto> result = scheduleService.getScheduleForClassOnDate(1L, monday);

        // then
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getSubject()).isEqualTo("Математика");
        assertThat(result.get(0).getTeacherFullName()).isEqualTo("Иванов Пётр Сергеевич");

        verify(schoolClassRepository).existsById(1L);
        verify(scheduleEntryRepository).findByClassAndDayOfWeek(1L, DayOfWeek.MONDAY);
    }

    @Test
    @DisplayName("Бросает ResourceNotFoundException, если класс не существует")
    void shouldThrowWhenClassNotFound() {
        // given
        when(schoolClassRepository.existsById(999L)).thenReturn(false);

        // when / then
        assertThatThrownBy(() ->
                scheduleService.getScheduleForClassOnDate(999L, LocalDate.of(2024, 1, 15)))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("999");

        // репозиторий расписания не должен был вообще дёргаться
        verify(scheduleEntryRepository, never())
                .findByClassAndDayOfWeek(any(), any());
    }

    @Test
    @DisplayName("Возвращает пустой список, если на день недели нет занятий")
    void shouldReturnEmptyListWhenNoEntries() {
        // given
        LocalDate sunday = LocalDate.of(2024, 1, 14);
        when(schoolClassRepository.existsById(1L)).thenReturn(true);
        when(scheduleEntryRepository.findByClassAndDayOfWeek(eq(1L), eq(DayOfWeek.SUNDAY)))
                .thenReturn(List.of());

        // when
        List<ScheduleEntryDto> result = scheduleService.getScheduleForClassOnDate(1L, sunday);

        // then
        assertThat(result).isEmpty();
    }

    @Test
    @DisplayName("Правильно конвертирует дату в день недели (вторник)")
    void shouldConvertDateToDayOfWeek() {
        // given
        LocalDate tuesday = LocalDate.of(2024, 1, 16);
        when(schoolClassRepository.existsById(1L)).thenReturn(true);
        when(scheduleEntryRepository.findByClassAndDayOfWeek(1L, DayOfWeek.TUESDAY))
                .thenReturn(List.of());

        // when
        scheduleService.getScheduleForClassOnDate(1L, tuesday);

        // then — проверяем что в репозиторий ушёл именно TUESDAY
        verify(scheduleEntryRepository).findByClassAndDayOfWeek(1L, DayOfWeek.TUESDAY);
    }
}