package com.example.school.service;

import com.example.school.dto.SchoolClassDto;
import com.example.school.repository.SchoolClassRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SchoolClassService {

    private final SchoolClassRepository schoolClassRepository;
    private final EntityMapper mapper;

    public Page<SchoolClassDto> findAll(Pageable pageable) {
        return schoolClassRepository.findAll(pageable)
                .map(mapper::toDto);
    }
}