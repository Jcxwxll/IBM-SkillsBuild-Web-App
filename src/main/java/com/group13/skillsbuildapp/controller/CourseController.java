package com.group13.skillsbuildapp.controller;

import com.group13.skillsbuildapp.model.Course;
import com.group13.skillsbuildapp.repository.CourseRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;
import java.util.stream.Collectors;

@Controller
public class CourseController {

    private final CourseRepository courseRepository;

    public CourseController(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @GetMapping("/dashboard")
    public String showCoursesOnDashboard(Model model) {
        // fetching all the courses from the database
        List<Course> courses = courseRepository.findAll();

        // fetching all unique categories for the course dropdown
        List<String> categories = courses.stream()   // converts list of courses into individual elements
                .map(Course::getCategory)   // fetches category attribute from the course entity
                .distinct()   // ensures that these categories are distinct
                .collect(Collectors.toList());   // converts the elements back into its original list format

        // adding courses and categories to the model
        model.addAttribute("courses", courses);
        model.addAttribute("categories", categories);
        return "dashboard";
    }

    @GetMapping("/search")
    public String searchCourse(
            @RequestParam(required = false) String query,
            @RequestParam(required = false) String category,
            Model model) {

        List<Course> filteredCourses;

        if ((query == null || query.isEmpty()) && (category == null || category.isEmpty())) {
            // no input, so all courses are shown
            filteredCourses = courseRepository.findAll();
        } else if (query != null && !query.isEmpty() && (category == null || category.isEmpty())) {
            // name only search
            filteredCourses = courseRepository.findByNameContainingIgnoreCase(query);
        } else if ((query == null || query.isEmpty()) && category != null && !category.isEmpty()) {
            // category only search
            filteredCourses = courseRepository.findByCategory(category);
        } else {
            // name and category search
            filteredCourses = courseRepository.findByNameContainingIgnoreCaseAndCategory(query, category);
        }

        // ensures filteredCourses contains unique entries
        filteredCourses = filteredCourses.stream().distinct().collect(Collectors.toList());

        // ensures that all categories will show in the dropdown no matter what the page is
        List<String> allCategories = courseRepository.findAll().stream()
                .map(Course::getCategory)
                .distinct()
                .collect(Collectors.toList());

        // if no results found, show "No results"
        if (filteredCourses.isEmpty()) {
            model.addAttribute("noResults", true);
        }

        model.addAttribute("courses", filteredCourses);
        model.addAttribute("categories", allCategories);
        return "dashboard";
    }
}