package com.group13.skillsbuildapp.controller;

import com.group13.skillsbuildapp.model.StartRecord;
import com.group13.skillsbuildapp.repository.StartRecordRepository;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/starts")
public class StartRestController {

    private final StartRecordRepository repository;

    public StartRestController(StartRecordRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public StartRecord recordCompletion(@RequestBody StartRecord record) {
        record.setStartDate(LocalDateTime.now());
        return repository.save(record);
    }

    @GetMapping("/{username}")
    public List<StartRecord> getHistory(@PathVariable String username) {
        return repository.findByUsername(username);
    }
}


