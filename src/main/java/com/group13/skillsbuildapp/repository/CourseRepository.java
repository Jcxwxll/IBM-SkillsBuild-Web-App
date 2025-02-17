package com.group13.skillsbuildapp.repository;

import com.group13.skillsbuildapp.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    // search by name
    List<Course> findByNameContainingIgnoreCase(String name);

    // search by category
    List<Course> findByCategory(String category);

    // search by name and category
    List<Course> findByNameContainingIgnoreCaseAndCategory(String name, String category);
}
