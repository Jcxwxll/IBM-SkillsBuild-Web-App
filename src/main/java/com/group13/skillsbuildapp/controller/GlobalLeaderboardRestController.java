package com.group13.skillsbuildapp.controller;

import com.group13.skillsbuildapp.dto.GlobalLeaderboard;
import com.group13.skillsbuildapp.repository.UserRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;


@RestController
@RequestMapping("/globalleaderboard")
public class GlobalLeaderboardRestController {

    // used to access leaderboard information from the database
    private final UserRepository userRepository;

    public GlobalLeaderboardRestController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // method is called when a GET request is made
    // it returns the leaderboard in the form of a list
    @GetMapping
    public List<GlobalLeaderboard> getLeaderboard() {
        return userRepository.findLeaderboard();
    }
}