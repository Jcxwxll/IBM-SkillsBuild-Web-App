package com.group13.skillsbuildapp.controller;

import com.group13.skillsbuildapp.model.CompletionRecord;
import com.group13.skillsbuildapp.repository.CompletionRecordRepository;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/completions")
public class CompletionController {

    private final CompletionRecordRepository repository;

    public CompletionController(CompletionRecordRepository repository) {
        this.repository = repository;
    }

    // Record a new course completion. The courseId and studentId come from the request,
    // and the completionDate is set to the current time.
    @PostMapping
    public CompletionRecord recordCompletion(@RequestBody CompletionRecord record) {
        record.setCompletionDate(LocalDateTime.now());
        return repository.save(record);
    }

    // Retrieve a student's completion history by their 9-digit studentId
    @GetMapping("/{studentId}")
    public List<CompletionRecord> getHistory(@PathVariable Long studentId) {
        return repository.findByStudentId(studentId);
    }
}


