package com.group13.skillsbuildapp.controller;

import com.group13.skillsbuildapp.model.Course;
import com.group13.skillsbuildapp.model.UserComment;
import com.group13.skillsbuildapp.repository.CourseRepository;
import com.group13.skillsbuildapp.repository.UserCommentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/comments")
public class CommentRestController {

    private final UserCommentRepository userCommentRepository;
    private final CourseRepository courseRepository;

    public CommentRestController(UserCommentRepository userCommentRepository, CourseRepository courseRepository) {
        this.userCommentRepository = userCommentRepository;
        this.courseRepository = courseRepository;
    }

    // POST /comments: Create a new comment with proper error handling.
    @PostMapping
    public ResponseEntity<?> addComment(@RequestBody UserComment comment) {
        Long courseId = comment.getCourseId();
        Optional<Course> courseOpt = courseRepository.findById(courseId);
        if (!courseOpt.isPresent()) {
            return ResponseEntity.badRequest().body("Course with id " + courseId + " does not exist.");
        }

        // Retrieve the currently authenticated user's email.
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated() || auth instanceof AnonymousAuthenticationToken) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("User not authenticated.");
        }
        // Override any userEmail sent from the client.
        comment.setUserEmail(auth.getName());
        comment.setCreatedAt(LocalDateTime.now());
        UserComment saved = userCommentRepository.save(comment);
        return ResponseEntity.ok(saved);
    }

    // GET /comments/course/{courseId}: Fetch comments for a specific course.
    @GetMapping("/course/{courseId}")
    public List<UserComment> getCommentsByCourse(@PathVariable Long courseId) {
        return userCommentRepository.findByCourseIdOrderByCreatedAtDesc(courseId);
    }

    // (Optional) GET /comments: Fetch all comments.
    @GetMapping
    public List<UserComment> getAllComments() {
        return userCommentRepository.findAll();
    }
}
