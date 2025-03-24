package com.group13.skillsbuildapp.controller;

import com.group13.skillsbuildapp.model.UserComment;
import com.group13.skillsbuildapp.repository.UserCommentRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/comments")
public class AdminCommentsController {

    private final UserCommentRepository commentRepository;

    public AdminCommentsController(UserCommentRepository commentRepository) {
        this.commentRepository = commentRepository;
    }

    // GET: Display all comments for moderation
    @GetMapping
    public String listComments(Model model) {
        model.addAttribute("comments", commentRepository.findAll());
        return "admin/comments-moderation"; // This template will be created next.
    }

    // POST: Delete a comment by ID
    @PostMapping("/delete/{id}")
    public String deleteComment(@PathVariable Long id) {
        commentRepository.deleteById(id);
        return "redirect:/admin/comments";
    }
}
