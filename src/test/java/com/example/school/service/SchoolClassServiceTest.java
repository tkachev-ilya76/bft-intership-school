package com.example.school.service;

import com.example.school.dto.SchoolClassDto;
import com.example.school.entity.SchoolClass;
import com.example.school.repository.SchoolClassRepository;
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
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("SchoolClassService")
class SchoolClassServiceTest {

    @Mock
    private SchoolClassRepository schoolClassRepository;

    @Mock
    private EntityMapper mapper;

    @InjectMocks
    private SchoolClassService schoolClassService;

    @Test
    @DisplayName("Возвращает страницу классов, преобразованных в DTO")
    void shouldReturnPageOfSchoolClassDtos() {
        // given
        Pageable pageable = PageRequest.of(0, 10);

        SchoolClass c1 = SchoolClass.builder().id(1L).name("9А").build();
        SchoolClass c2 = SchoolClass.builder().id(2L).name("9Б").build();

        SchoolClassDto dto1 = SchoolClassDto.builder().id(1L).name("9А").build();
        SchoolClassDto dto2 = SchoolClassDto.builder().id(2L).name("9Б").build();

        Page<SchoolClass> page = new PageImpl<>(List.of(c1, c2), pageable, 2);
        when(schoolClassRepository.findAll(pageable)).thenReturn(page);
        when(mapper.toDto(c1)).thenReturn(dto1);
        when(mapper.toDto(c2)).thenReturn(dto2);

        // when
        Page<SchoolClassDto> result = schoolClassService.findAll(pageable);

        // then
        assertThat(result.getContent()).hasSize(2);
        assertThat(result.getContent().get(0).getName()).isEqualTo("9А");
        assertThat(result.getContent().get(1).getName()).isEqualTo("9Б");
    }
}