package com.group13.skillsbuildapp;

import com.group13.skillsbuildapp.model.Course;
import com.group13.skillsbuildapp.model.User;
import com.group13.skillsbuildapp.repository.CourseRepository;
import com.group13.skillsbuildapp.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.SpringApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.Optional;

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
			// 1) Attempt to seed sample courses if they don't already exist by name
			seedCourseIfMissing(
					courseRepo,
					"Introduction to AI",
					"https://academic.ibm.com/a2mt/downloads/artificial_intelligence#/",
					"Learn the basics of Artificial Intelligence and its real-world applications.",
					"AI & Machine Learning",
					"Beginner"
			);
			seedCourseIfMissing(
					courseRepo,
					"IBM Cloud",
					"https://academic.ibm.com/a2mt/downloads/ibm_cloud#/",
					"Explore IBM Cloud services, deployment models, and best practices.",
					"Cloud Computing",
					"Intermediate"
			);
			seedCourseIfMissing(
					courseRepo,
					"Data Science",
					"https://academic.ibm.com/a2mt/downloads/data_science#/",
					"Master essential data analysis and machine learning techniques.",
					"Data Analysis",
					"Advanced"
			);
			seedCourseIfMissing(
					courseRepo,
					"Open Source",
					"https://skills.yourlearning.ibm.com/activity/URL-4B9F8C797BBC?channelId=CNL_LCB_1616516409884",
					"Learn about Open Source Software in detail.",
					"Web Development",
					"Beginner"
			);
			seedCourseIfMissing(
					courseRepo,
					"Presentation Mastery",
					"https://skills.yourlearning.ibm.com/activity/ILB-QPDKNWEKJEPN2QPX",
					"Present with a purpose; master presentation techniques.",
					"Professional Skills",
					"Beginner"
			);
			seedCourseIfMissing(
					courseRepo,
					"Teamwork: Collaboration",
					"https://skills.yourlearning.ibm.com/activity/ILB-NKQEJMVEKJJQ3YJM",
					"Learn to collaborate with your team under pressure.",
					"Professional Skills",
					"Beginner"
			);
			seedCourseIfMissing(
					courseRepo,
					"Flappy Bird Game",
					"https://skills.yourlearning.ibm.com/activity/URL-9362FE18CBB1",
					"Code your own Flappy Bird Game.",
					"Web Development",
					"Advanced"
			);
			seedCourseIfMissing(
					courseRepo,
					"Learn Git",
					"https://skills.yourlearning.ibm.com/activity/URL-BED66EF3E2A3",
					"Master GitHub essentials for version control.",
					"Web Development",
					"Intermediate"
			);
			seedCourseIfMissing(
					courseRepo,
					"Ethics for AI",
					"https://skills.yourlearning.ibm.com/activity/URL-F41D1D3FAA60",
					"Explore the ethics surrounding AI systems.",
					"AI & Machine Learning",
					"Beginner"
			);
			seedCourseIfMissing(
					courseRepo,
					"Data Visualization",
					"https://skills.yourlearning.ibm.com/activity/SN-COURSE-V1:COGNITIVECLASS+DV0101EN+V2",
					"Visualize data structures and outputs with Python.",
					"Data Analysis",
					"Intermediate"
			);

			// 2) Create an admin user if none exists
			userRepo.findByEmail("admin@skillsbuild.com").ifPresentOrElse(
					adminUser -> {
						// If found, do nothing
					},
					() -> {
						// If not found, create a new admin
						User admin = new User(
								"Admin",                // name
								"admin@skillsbuild.com",// email
								encoder.encode("admin123"), // hashed password
								"ADMIN"                // role
						);
						userRepo.save(admin);
					}
			);
		};
	}

	// avoid duplicate entries
	private void seedCourseIfMissing(
			CourseRepository courseRepo,
			String name,
			String url,
			String description,
			String category,
			String difficulty
	) {
		// assume 'name' is unique in the DB.
		Optional<Course> existing = courseRepo.findByNameContainingIgnoreCase(name)
				.stream()
				.filter(c -> c.getName().equalsIgnoreCase(name))
				.findFirst();

		if (existing.isEmpty()) {
			// Not found => create a new course
			Course newCourse = new Course(name, url, description, category, difficulty);
			courseRepo.save(newCourse);
		}
	}
}
