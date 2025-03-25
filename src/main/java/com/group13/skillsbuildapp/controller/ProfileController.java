package com.group13.skillsbuildapp.controller;

import com.group13.skillsbuildapp.model.User;
import com.group13.skillsbuildapp.repository.UserRepository;
import com.group13.skillsbuildapp.service.UserService;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

/**
 * Controller for viewing and updating profiles (both personal and friends).
 */
@Controller
public class ProfileController {

    private final UserRepository userRepository;
    private final UserService userService;

    public ProfileController(UserRepository userRepository, UserService userService) {
        this.userRepository = userRepository;
        this.userService = userService;
    }

    /**
     * 1) Original: Show the currently logged-in user's profile (editable).
     *    Example route: GET /profile
     */
    @GetMapping("/profile")
    public String showOwnProfile(@AuthenticationPrincipal User loggedInUser, Model model) {
        User userFromDb = userRepository.findById(loggedInUser.getId())
                .orElse(loggedInUser);
        model.addAttribute("user", userFromDb);
        // "isOwner" = true because it's your own profile
        model.addAttribute("isOwner", true);
        return "profile";
    }

    /**
     * 2) NEW: View another user's profile by ID (or your own), read-only if it's a friend.
     *    Example route: GET /profile/5
     */
    @GetMapping("/profile/{id}")
    public String showProfileById(@PathVariable("id") Long id,
                                  @AuthenticationPrincipal User loggedInUser,
                                  Model model) {
        // 1) Find the target user
        User targetUser = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found."));

        // 2) If it's the logged-in user's own ID, allow editing
        if (id.equals(loggedInUser.getId())) {
            model.addAttribute("user", targetUser);
            model.addAttribute("isOwner", true);
            return "profile";
        }

        // 3) Otherwise, check if the target user is in the logged-in user's friend set
        //    (We retrieve the "full" loggedInUser from DB to ensure we have the .getFriends() loaded)
        User refreshedLoggedInUser = userRepository.findById(loggedInUser.getId())
                .orElse(loggedInUser);

        if (!refreshedLoggedInUser.getFriends().contains(targetUser)) {
            // If not a friend, deny access or throw 403
            throw new AccessDeniedException("You can only view your own or your friend's profile.");
        }

        // 4) It's a friend, so show read-only version
        model.addAttribute("user", targetUser);
        model.addAttribute("isOwner", false);
        return "profile";
    }

    /**
     * Edit the logged-in user’s own profile (POST /profile).
     * If a new file is uploaded, store it in the DB as a blob.
     */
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
        model.addAttribute("isOwner", true);

        return "profile";
    }
}
