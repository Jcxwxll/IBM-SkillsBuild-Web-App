package com.group13.skillsbuildapp.controller;

import com.group13.skillsbuildapp.model.Course;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Arrays;
import java.util.List;

@Controller
public class CourseController {
    @GetMapping("/courses")
    public String showCourses(Model model) {
        List<Course> courses = Arrays.asList(
                new Course("Introduction to AI", "https://academic.ibm.com/a2mt/downloads/artificial_intelligence#/"),
                new Course("IBM Cloud", "https://academic.ibm.com/a2mt/downloads/ibm_cloud#/"),
                new Course("Dat science", " https://academic.ibm.com/a2mt/downloads/data_science#/")
        );

        model.addAttribute("courses", courses);
        return "courses"; // This should match courses.html in your templates folder
    }
}