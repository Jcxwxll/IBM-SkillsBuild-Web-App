package com.group13.skillsbuildapp.repository;

import com.group13.skillsbuildapp.model.StartRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface StartRecordRepository extends JpaRepository<StartRecord, String> {
    // find records by username
    List<StartRecord> findByUsername(String username);

}


