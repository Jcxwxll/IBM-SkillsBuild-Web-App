package com.group13.skillsbuildapp.controller;

import com.group13.skillsbuildapp.model.UserComment;
import com.group13.skillsbuildapp.repository.UserCommentRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/comments")
public class CommentRestController {

    private final UserCommentRepository userCommentRepository;

    public CommentRestController(UserCommentRepository userCommentRepository) {
        this.userCommentRepository = userCommentRepository;
    }

    // POST /comments => Create a new comment
    @PostMapping
    public UserComment addComment(@RequestBody UserComment comment) {
        comment.setCreatedAt(LocalDateTime.now());
        return userCommentRepository.save(comment);
    }

    // GET /comments/course/{courseId} => Fetch comments for a specific course
    @GetMapping("/course/{courseId}")
    public List<UserComment> getCommentsByCourse(@PathVariable Long courseId) {
        return userCommentRepository.findByCourseIdOrderByCreatedAtDesc(courseId);
    }

    // (Optional) GET /comments => fetch ALL comments
    @GetMapping
    public List<UserComment> getAllComments() {
        return userCommentRepository.findAll();
    }
}
