package com.group13.skillsbuildapp.controller;

import com.group13.skillsbuildapp.model.User;
import com.group13.skillsbuildapp.repository.UserRepository;
import com.group13.skillsbuildapp.service.UserService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@Controller
public class ProfileController {

    private final UserRepository userRepository;
    private final UserService userService;

    // This is where we store uploaded images locally.
    // Adjust path as needed (e.g. "C:/uploads/" on Windows)
    @Value("${user.profile.upload-dir:uploads/}")
    private String uploadDir;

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

            // 2) If user uploaded a new pic, handle it
            if (profilePicFile != null && !profilePicFile.isEmpty()) {
                // Generate a unique filename, e.g. userID + original name
                String originalFilename = profilePicFile.getOriginalFilename();
                String newFilename = loggedInUser.getId() + "_" + System.currentTimeMillis()
                        + "_" + (originalFilename != null ? originalFilename : "profilePic");

                // Ensure uploadDir exists
                File uploadDirectory = new File(uploadDir);
                if (!uploadDirectory.exists()) {
                    uploadDirectory.mkdirs();
                }

                // Save the file locally
                File destFile = new File(uploadDirectory, newFilename);
                profilePicFile.transferTo(destFile);

                // Update user's profilePicturePath in DB
                userService.updateUserProfilePicture(loggedInUser.getId(), newFilename);
            }

            model.addAttribute("successMessage", "Profile updated successfully!");

        } catch (IOException e) {
            model.addAttribute("errorMessage", "Error uploading file: " + e.getMessage());
        } catch (Exception e) {
            model.addAttribute("errorMessage", "Error updating profile: " + e.getMessage());
        }

        // Reload updated user
        User updatedUser = userRepository.findById(loggedInUser.getId())
                .orElse(loggedInUser);
        model.addAttribute("user", updatedUser);

        return "profile";
    }
}
