package com.group13.skillsbuildapp.controller;

import com.group13.skillsbuildapp.service.UserService;
import org.springframework.stereotype.Controller;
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
                               @RequestParam String password, @RequestParam String role) {
        // Register a new user with the service
        userService.registerUser(name, email, password, role);
        // After successful registration, redirect to login
        return "redirect:/login";
    }

    @GetMapping("/dashboard")
    public String showDashboard() {
        // Renders dashboard.html (create it if not already present)
        return "dashboard";
    }

    @GetMapping("/forgot-password")
    public String showForgotPasswordPage() {
        return "forgot-password"; // Renders forgot-password.html
    }

}
