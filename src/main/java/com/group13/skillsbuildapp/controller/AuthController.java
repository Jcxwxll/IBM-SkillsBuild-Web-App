package com.group13.skillsbuildapp.controller;

import com.group13.skillsbuildapp.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/")
    public String home() {
        // Redirecting root (/) to the login page
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String showLoginPage() {
        // Renders login.html
        return "login";
    }

    @GetMapping("/register")
    public String showRegisterPage() {
        // Renders register.html
        return "register";
    }

    // Updated to include "name" in the request parameters
    @PostMapping("/register")
    public String registerUser(@RequestParam String name,
                               @RequestParam String email,
                               @RequestParam String password) {
        // Register a new user with the service
        userService.registerUser(name, email, password);
        // After successful registration, redirect to login
        return "redirect:/login";
    }

    // ============= FORGOT PASSWORD (SIMPLE VERSION) =============

    // 1) Show the Forgot Password page (GET)
    @GetMapping("/forgot-password")
    public String showForgotPasswordPage() {
        return "forgot-password"; // Renders forgot-password.html
    }

    // 2) Handle form submission (POST) from forgot-password.html
    //    This will find user by email, update password, and show success or error.
    @PostMapping("/forgot-password")
    public String processForgotPassword(
            @RequestParam("email") String email,
            @RequestParam("newPassword") String newPassword,
            Model model
    ) {
        try {
            userService.resetPasswordByEmail(email, newPassword);
            model.addAttribute("successMessage", "Password updated successfully!");
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
        }
        return "forgot-password";
    }
}
