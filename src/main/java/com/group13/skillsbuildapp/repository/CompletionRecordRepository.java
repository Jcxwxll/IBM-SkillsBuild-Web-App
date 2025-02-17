package com.group13.skillsbuildapp.repository;

import com.group13.skillsbuildapp.model.CompletionRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CompletionRecordRepository extends JpaRepository<CompletionRecord, String> {
    // find records by studentID
    List<CompletionRecord> findByUsername(String username);

}


