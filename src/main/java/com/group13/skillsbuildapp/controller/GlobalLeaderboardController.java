package com.group13.skillsbuildapp.controller;

import com.group13.skillsbuildapp.dto.GlobalLeaderboard;
import com.group13.skillsbuildapp.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;


@Controller
public class GlobalLeaderboardController {

    private final UserRepository userRepository;

    public GlobalLeaderboardController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/globalleaderboard")
    public String getGlobalLeaderboard(Model model) {
        // fetch leaderboard data
        List<GlobalLeaderboard> globalleaderboard = userRepository.findGlobalLeaderboard();
        model.addAttribute("globalleaderboard", globalleaderboard);
        return "globalleaderboard";
    }
}