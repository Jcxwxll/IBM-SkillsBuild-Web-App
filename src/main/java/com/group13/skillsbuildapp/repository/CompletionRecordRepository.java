package com.group13.skillsbuildapp.repository;

import com.group13.skillsbuildapp.model.CompletionRecord;
import com.group13.skillsbuildapp.model.Course;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CompletionRecordRepository extends JpaRepository<CompletionRecord, Long> {

    // Find records by username
    List<CompletionRecord> findByUsername(String username);

    // Find top (N) most completed courses, ordered by the count of completion records
    @Query("SELECT cr.course FROM CompletionRecord cr GROUP BY cr.course ORDER BY COUNT(cr.id) DESC")
    Page<Course> findMostPopularCourses(Pageable pageable);
}
