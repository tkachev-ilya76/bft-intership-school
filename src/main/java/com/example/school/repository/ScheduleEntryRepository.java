package com.example.school.repository;

import com.example.school.entity.ScheduleEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.DayOfWeek;
import java.util.List;

public interface ScheduleEntryRepository extends JpaRepository<ScheduleEntry, Long> {

    @Query("""
        SELECT s FROM ScheduleEntry s
        JOIN FETCH s.teacher
        JOIN FETCH s.schoolClass
        WHERE s.schoolClass.id = :classId
          AND s.dayOfWeek = :dayOfWeek
        ORDER BY s.startTime
    """)
    List<ScheduleEntry> findByClassAndDayOfWeek(
            @Param("classId") Long classId,
            @Param("dayOfWeek") DayOfWeek dayOfWeek
    );
}