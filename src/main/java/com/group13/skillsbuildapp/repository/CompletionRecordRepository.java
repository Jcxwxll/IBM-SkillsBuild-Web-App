package com.group13.skillsbuildapp.repository;

import com.group13.skillsbuildapp.model.CompletionRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CompletionRecordRepository extends JpaRepository<CompletionRecord, Long> {
    // find records by studentID
    List<CompletionRecord> findByStudentId(Long studentId);
}


