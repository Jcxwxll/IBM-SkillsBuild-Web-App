package com.group13.skillsbuildapp.controller;

import com.group13.skillsbuildapp.model.UserComment;
import com.group13.skillsbuildapp.repository.UserCommentRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@Controller
@RequestMapping("/course/{courseId}/comments")
public class CourseCommentController {

    private final UserCommentRepository commentRepo;

    public CourseCommentController(UserCommentRepository commentRepo) {
        this.commentRepo = commentRepo;
    }

    // Display the comments for a specific course, plus a form to add a new comment.
    @GetMapping
    public String viewComments(@PathVariable Long courseId, Model model) {
        List<UserComment> comments = commentRepo.findByCourseIdOrderByCreatedAtDesc(courseId);
        model.addAttribute("comments", comments);
        model.addAttribute("courseId", courseId);
        // Provide an empty comment object for the form
        model.addAttribute("newComment", new UserComment());
        return "course-comments";
    }

    // Process the comment submission
    @PostMapping
    public String addComment(@PathVariable Long courseId,
                             @ModelAttribute("newComment") UserComment newComment,
                             Authentication authentication) {
        // Automatically set courseId and the user's email from authentication
        newComment.setCourseId(courseId);
        newComment.setUserEmail(authentication.getName());
        newComment.setCreatedAt(LocalDateTime.now());
        commentRepo.save(newComment);
        return "redirect:/course/" + courseId + "/comments";
    }
}
