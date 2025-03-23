package com.group13.skillsbuildapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CompletionController {

    @GetMapping("/recordcompletion")
    public String showRecordCompletionPage() {
        return "recordcompletion";
    }
}

