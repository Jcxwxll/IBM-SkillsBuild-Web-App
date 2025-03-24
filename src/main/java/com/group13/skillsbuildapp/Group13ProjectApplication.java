package com.group13.skillsbuildapp;

import com.group13.skillsbuildapp.model.Course;
import com.group13.skillsbuildapp.model.User;
import com.group13.skillsbuildapp.repository.CourseRepository;
import com.group13.skillsbuildapp.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class Group13ProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(Group13ProjectApplication.class, args);
	}

	@Bean
	public CommandLineRunner loadInitialData(
			CourseRepository courseRepo,
			UserRepository userRepo,
			BCryptPasswordEncoder encoder
	) {
		return args -> {

			// 1) Seed some sample courses if none exist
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

			// 2) Seed an admin user if none exists
			userRepo.findByEmail("admin@skillsbuild.com").ifPresentOrElse(
					adminUser -> {
						// If found, do nothing
					},
					() -> {
						// If not found, create a new admin
						User admin = new User(
								"Admin", // name
								"admin@skillsbuild.com", // email
								encoder.encode("admin123"), // hashed password
								"ADMIN" // role
						);
						userRepo.save(admin);
					}
			);
		};
	}
}
