package com.example.school.service;

import com.example.school.dto.TeacherDto;
import com.example.school.repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TeacherService {

    private final TeacherRepository teacherRepository;
    private final EntityMapper mapper;

    public Page<TeacherDto> findAll(Pageable pageable) {
        return teacherRepository.findAll(pageable)
                .map(mapper::toDto);
    }
}