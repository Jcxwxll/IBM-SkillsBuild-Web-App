package com.group13.skillsbuildapp.repository;

import com.group13.skillsbuildapp.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    // No extra code needed; basic CRUD is provided by JpaRepository
}
