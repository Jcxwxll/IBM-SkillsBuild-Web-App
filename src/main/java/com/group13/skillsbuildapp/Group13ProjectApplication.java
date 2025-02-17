package com.group13.skillsbuildapp;

import com.group13.skillsbuildapp.model.Course;
import com.group13.skillsbuildapp.repository.CourseRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Group13ProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(Group13ProjectApplication.class, args);
	}

	@Bean
	public CommandLineRunner loadInitialCourses(CourseRepository courseRepo) {
		return args -> {
			// If the table is empty, add some sample courses with a category
			if (courseRepo.count() == 0) {
				courseRepo.save(new Course(
						"Introduction to AI",
						"https://academic.ibm.com/a2mt/downloads/artificial_intelligence#/",
						"Learn the basics of Artificial Intelligence and its real-world applications.",
						"AI & Machine Learning",
						"Beginner"
				));
				courseRepo.save(new Course(
						"IBM Cloud",
						"https://academic.ibm.com/a2mt/downloads/ibm_cloud#/",
						"Explore IBM Cloud services, deployment models, and best practices.",
						"Cloud Computing",
						"Intermediate"
				));
				courseRepo.save(new Course(
						"Data Science",
						"https://academic.ibm.com/a2mt/downloads/data_science#/",
						"Master essential data analysis and machine learning techniques.",
						"Data Analysis",
						"Advanced"
				));
			}
		};
	}
}
