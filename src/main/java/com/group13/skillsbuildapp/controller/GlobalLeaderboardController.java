package com.group13.skillsbuildapp.controller;

import com.group13.skillsbuildapp.dto.GlobalLeaderboard;
import com.group13.skillsbuildapp.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class GlobalLeaderboardController {

    private final UserRepository userRepository;
    private static final int pageSize = 10; // displays 10 leaderboard entries per page

    public GlobalLeaderboardController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/globalleaderboard")
    public String getGlobalLeaderboard(
            @RequestParam(defaultValue = "0") int page,
            Model model
    ) {
        // fetching all the global leaderboard data
        List<GlobalLeaderboard> totalGlobalLeaderboard = userRepository.findGlobalLeaderboard();
        int totalCount = totalGlobalLeaderboard.size();

        // calculating the number of pages that the leaderboard will span across
        int totalPages = (int) Math.ceil((double) totalCount / pageSize);

        // calculation that ensures that a max of 10 entries will be displayed regardless
        // of what page number you're on
        int startIndex = page * pageSize;
        int endIndex = Math.min(startIndex + pageSize, totalCount);

        // slicing the list to only display the items that are needed for that current page
        List<GlobalLeaderboard> pageLeaders = (startIndex < totalCount)
                ? totalGlobalLeaderboard.subList(startIndex, endIndex)
                : List.of();

        model.addAttribute("globalleaderboard", pageLeaders);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);

        return "globalleaderboard";
    }
}