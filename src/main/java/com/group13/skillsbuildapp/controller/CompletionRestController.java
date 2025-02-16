package com.group13.skillsbuildapp.controller;

import com.group13.skillsbuildapp.model.CompletionRecord;
import com.group13.skillsbuildapp.repository.CompletionRecordRepository;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/completions")
public class CompletionRestController {

    private final CompletionRecordRepository repository;

    public CompletionRestController(CompletionRecordRepository repository) {
        this.repository = repository;
    }

    // record new course completion
    @PostMapping
    public CompletionRecord recordCompletion(@RequestBody CompletionRecord record) {
        record.setCompletionDate(LocalDateTime.now());
        return repository.save(record);
    }

    // retrieve completion history by studentId
    @GetMapping("/{studentId}")
    public List<CompletionRecord> getHistory(@PathVariable Long studentId) {
        return repository.findByStudentId(studentId);
    }
}


