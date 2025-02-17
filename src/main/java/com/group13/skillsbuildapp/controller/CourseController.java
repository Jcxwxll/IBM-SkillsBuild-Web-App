package com.group13.skillsbuildapp.controller;

import com.group13.skillsbuildapp.model.Course;
import com.group13.skillsbuildapp.repository.CourseRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Map;

@Controller
public class CourseController {

    private final CourseRepository courseRepository;

    // hardcoding search results to 1 of 3 URLs
    private static final Map<String, String> COURSE_URLS = Map.of(
            "Artificial Intelligence", "https://academic.ibm.com/a2mt/downloads/artificial_intelligence#/",
            "IBM Cloud", "https://academic.ibm.com/a2mt/downloads/ibm_cloud#/",
            "Data Science", "https://academic.ibm.com/a2mt/downloads/data_science#/"
    );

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

    @GetMapping("/search")
    public String searchCourse(@RequestParam String query, Model model) {
        // Check if search bar input matches course url
        String url = COURSE_URLS.get(query);

        if (url != null) {
            // links to matched course page
            return "redirect:" + url;
        } else {
            // redirects to dashboard if no result is foudn
            List<Course> courses = courseRepository.findAll(); // Keep showing all courses
            model.addAttribute("courses", courses);
            model.addAttribute("noResults", true);
            return "dashboard";
        }
    }
}
