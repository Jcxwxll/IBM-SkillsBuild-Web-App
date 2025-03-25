package com.group13.skillsbuildapp.repository;

import com.group13.skillsbuildapp.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

    // Search by name (case-insensitive)
    List<Course> findByNameContainingIgnoreCase(String name);

    // Search by category (exact match)
    List<Course> findByCategory(String category);

    // Search by name + category
    List<Course> findByNameContainingIgnoreCaseAndCategory(String name, String category);
}
