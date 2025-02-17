package com.group13.skillsbuildapp.controller;

import com.group13.skillsbuildapp.model.Course;
import com.group13.skillsbuildapp.repository.CourseRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class CourseController {

    private final CourseRepository courseRepository;

    // Constructor injection of the repository
    public CourseController(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @GetMapping("/dashboard")
    public String showCoursesOnDashboard(Model model) {
        // Fetch courses from DB
        List<Course> courses = courseRepository.findAll();

        // Put them into the model so Thymeleaf can display
        model.addAttribute("courses", courses);

        // Return the name of the Thymeleaf template (e.g. "dashboard")
        return "dashboard";
    }
}
