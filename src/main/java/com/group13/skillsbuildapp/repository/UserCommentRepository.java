package com.group13.skillsbuildapp.repository;

import com.group13.skillsbuildapp.model.UserComment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserCommentRepository extends JpaRepository<UserComment, Long> {

    // If you want to fetch all comments for a given course:
    List<UserComment> findByCourseIdOrderByCreatedAtDesc(Long courseId);

    // Or, if you want all comments, you can just use findAll().
}
