package com.group13.skillsbuildapp.controller;

import    com.group13.skillsbuildapp.model.Course;
import com.group13.skillsbuildapp.repository.CompletionRecordRepository;
import com.group13.skillsbuildapp.repository.CourseRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.stream.Collectors;

@Controller
public class CourseController {

    private final CourseRepository courseRepository;
    private final CompletionRecordRepository completionRecordRepository;

    public CourseController(CourseRepository courseRepository,
                            CompletionRecordRepository completionRecordRepository) {
        this.courseRepository = courseRepository;
        this.completionRecordRepository = completionRecordRepository;
    }

    @GetMapping("/dashboard")
    public String showCoursesOnDashboard(Model model) {
        // 1) Fetch all courses for the main "Available Courses" section
        List<Course> courses = courseRepository.findAll();

        // 2) Fetch unique categories for the search dropdown
        List<String> categories = courses.stream()
                .map(Course::getCategory)
                .distinct()
                .collect(Collectors.toList());

        // 3) Fetch the top 3 most popular courses from the completion records
        //    This code depends on your CompletionRecordRepository implementation
        Page<Course> popularCoursesPage = completionRecordRepository.findMostPopularCourses(PageRequest.of(0, 3));
        List<Course> popularCourses = popularCoursesPage.getContent();

        // 4) Add everything to the model
        model.addAttribute("courses", courses);
        model.addAttribute("categories", categories);
        model.addAttribute("popularCourses", popularCourses);

        return "dashboard";
    }

    @GetMapping("/search")
    public String searchCourse(
            @RequestParam(required = false) String query,
            @RequestParam(required = false) String category,
            Model model
    ) {
        List<Course> filteredCourses;

        boolean hasQuery = (query != null && !query.isEmpty());
        boolean hasCategory = (category != null && !category.isEmpty());

        if (!hasQuery && !hasCategory) {
            // No search or filter => all courses
            filteredCourses = courseRepository.findAll();
        } else if (hasQuery && !hasCategory) {
            // Name-only search
            filteredCourses = courseRepository.findByNameContainingIgnoreCase(query);
        } else if (!hasQuery && hasCategory) {
            // Category-only search
            filteredCourses = courseRepository.findByCategory(category);
        } else {
            // Both name + category
            filteredCourses = courseRepository.findByNameContainingIgnoreCaseAndCategory(query, category);
        }

        // Ensure distinct entries
        filteredCourses = filteredCourses.stream().distinct().collect(Collectors.toList());

        // Always load all categories for the dropdown
        List<String> allCategories = courseRepository.findAll().stream()
                .map(Course::getCategory)
                .distinct()
                .collect(Collectors.toList());

        // If no results, display a "No results" message in the template
        if (filteredCourses.isEmpty()) {
            model.addAttribute("noResults", true);
        }

        model.addAttribute("courses", filteredCourses);
        model.addAttribute("categories", allCategories);
        return "dashboard";
    }
}
