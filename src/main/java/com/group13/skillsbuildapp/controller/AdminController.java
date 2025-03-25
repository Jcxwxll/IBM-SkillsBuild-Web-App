package com.group13.skillsbuildapp.controller;

import com.group13.skillsbuildapp.model.User;
import com.group13.skillsbuildapp.repository.UserRepository;
import com.group13.skillsbuildapp.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final UserRepository userRepository;
    private final UserService userService;

    public AdminController(UserRepository userRepository, UserService userService) {
        this.userRepository = userRepository;
        this.userService = userService;
    }

    // 1) View all users
    @GetMapping("/users")
    public String listUsers(Model model) {
        List<User> users = userRepository.findAll();
        model.addAttribute("users", users);
        return "admin/users"; // Thymeleaf template: admin/users.html
    }

    // 2) Show "Create User" form
    @GetMapping("/users/create")
    public String showCreateForm(Model model) {
        model.addAttribute("user", new User()); // empty form
        return "admin/create-user";
    }

    // 3) Handle form submission (CREATE)
    @PostMapping("/users")
    public String createUser(@ModelAttribute User user) {
        // Hash password if needed
        user.setPassword(userService.encodePassword(user.getPassword()));
        // Default to "USER" if no role was provided
        if (user.getRole() == null || user.getRole().isEmpty()) {
            user.setRole("USER");
        }
        userRepository.save(user);
        return "redirect:/admin/users";
    }

    // 4) Show "Edit User" form
    @GetMapping("/users/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid user ID: " + id));
        model.addAttribute("user", user);
        return "admin/edit-user";
    }

    // 5) Handle form submission (UPDATE)
    @PostMapping("/users/update/{id}")
    public String updateUser(@PathVariable Long id, @ModelAttribute User updatedUser) {
        User existing = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid user ID: " + id));

        // Update email
        existing.setEmail(updatedUser.getEmail());

        // If the updated user typed a non-blank password, re-hash it
        if (!updatedUser.getPassword().isBlank()) {
            existing.setPassword(userService.encodePassword(updatedUser.getPassword()));
        }

        // Update role
        existing.setRole(updatedUser.getRole());
        userRepository.save(existing);
        return "redirect:/admin/users";
    }

    // 6) DELETE user
    @GetMapping("/users/delete/{id}")
    public String deleteUser(@PathVariable Long id) {
        userRepository.deleteById(id);
        return "redirect:/admin/users";
    }
}


