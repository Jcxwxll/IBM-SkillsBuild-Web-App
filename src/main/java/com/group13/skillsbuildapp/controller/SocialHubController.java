package com.group13.skillsbuildapp.controller;

import com.group13.skillsbuildapp.model.User;
import com.group13.skillsbuildapp.service.FriendService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.Set;

@Controller
public class SocialHubController {

    @Autowired
    private FriendService friendService;

    @GetMapping("/socialhub")
    public String getSocialHub(Model model, Principal principal) {
        // Load the current user's friends (this will also refresh completedCourses)
        Set<User> friends = friendService.getFriendsForCurrentUser(principal);

        // Load friend leaderboard (sorted by updated completedCourses)
        List<User> friendLeaderboard = friendService.getFriendLeaderboard(principal);

        model.addAttribute("friends", friends);
        model.addAttribute("friendLeaderboard", friendLeaderboard);
        return "socialhub";
    }

    @PostMapping("/socialhub/addFriend")
    public String addFriend(@RequestParam("friendUsername") String friendUsername,
                            Model model, Principal principal) {
        boolean success = friendService.addFriend(friendUsername, principal);
        if (!success) {
            model.addAttribute("error", "Unable to add friend. Please check the username or try again.");
        } else {
            model.addAttribute("success", "Friend added successfully.");
        }
        return "redirect:/socialhub";
    }
}
