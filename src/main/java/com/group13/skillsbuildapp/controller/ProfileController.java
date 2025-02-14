package com.group13.skillsbuildapp.controller;

import com.group13.skillsbuildapp.model.User;
import com.group13.skillsbuildapp.repository.UserRepository;
import com.group13.skillsbuildapp.service.UserService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Controller
public class ProfileController {

    private final UserRepository userRepository;
    private final UserService userService;

    public ProfileController(UserRepository userRepository, UserService userService) {
        this.userRepository = userRepository;
        this.userService = userService;
    }

    @GetMapping("/profile")
    public String showProfilePage(@AuthenticationPrincipal User loggedInUser, Model model) {
        User userFromDb = userRepository.findById(loggedInUser.getId())
                .orElse(loggedInUser);

        model.addAttribute("user", userFromDb);
        return "profile";
    }

    @PostMapping("/profile")
    public String updateProfile(@AuthenticationPrincipal User loggedInUser,
                                @RequestParam String name,
                                @RequestParam String bio,
                                @RequestParam String preferredLearningTopic,
                                @RequestParam(value="profilePicture", required=false) MultipartFile profilePicFile,
                                Model model) {
        try {
            // 1) Update name, bio, topic
            userService.updateUserProfile(loggedInUser.getId(), name, bio, preferredLearningTopic);

            // 2) If a new profile picture was uploaded, read it into a byte array
            if (profilePicFile != null && !profilePicFile.isEmpty()) {
                byte[] fileBytes = profilePicFile.getBytes();
                userService.updateUserProfilePictureBlob(loggedInUser.getId(), fileBytes);
            }

            model.addAttribute("successMessage", "Profile updated successfully!");

        } catch (IOException e) {
            model.addAttribute("errorMessage", "Error reading the uploaded file: " + e.getMessage());
        } catch (Exception e) {
            model.addAttribute("errorMessage", "Error updating profile: " + e.getMessage());
        }

        // Reload updated user from DB
        User updatedUser = userRepository.findById(loggedInUser.getId())
                .orElse(loggedInUser);
        model.addAttribute("user", updatedUser);

        return "profile";
    }
}
