package com.group13.skillsbuildapp.controller;

import com.group13.skillsbuildapp.model.Course;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Arrays;
import java.util.List;

@Controller
public class CourseController {

    @GetMapping("/dashboard")
    public String showCourses(Model model) {
        List<Course> courses = Arrays.asList(
                new Course("Introduction to AI",
                        "https://skills.yourlearning.ibm.com/activity/PLAN-7913EE1DB030?channelId=CNL_LCB_1567443069285",
                        "Learn the basics of Artificial Intelligence and its real-world applications."),
                new Course("IBM Cloud",
                        "https://skillsbuild.org/cloud-course",
                        "Explore IBM Cloud services, deployment models, and best practices."),
                new Course("Data Science",
                        "https://skillsbuild.org/data-science-course",
                        "Master essential data analysis and machine learning techniques.")
        );

        model.addAttribute("courses", courses);
        return "dashboard"; // or "dashboard" if you prefer
    }
}
