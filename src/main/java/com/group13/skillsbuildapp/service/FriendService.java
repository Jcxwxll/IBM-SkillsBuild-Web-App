package com.group13.skillsbuildapp.service;

import com.group13.skillsbuildapp.dto.GlobalLeaderboard;
import com.group13.skillsbuildapp.model.User;
import com.group13.skillsbuildapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.security.Principal;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class FriendService {

    @Autowired
    private UserRepository userRepository;

    // Get the current logged-in user using Principal (assuming username is set)
    public User getCurrentUser(Principal principal) {
        return userRepository.findByUsername(principal.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    // Add a friend for the current user based on the friend's username.
    public boolean addFriend(String friendUsername, Principal principal) {
        User currentUser = getCurrentUser(principal);
        Optional<User> friendOpt = userRepository.findByUsername(friendUsername);
        if (friendOpt.isEmpty()) {
            return false; // Friend not found.
        }
        User friend = friendOpt.get();
        // Prevent adding yourself.
        if (currentUser.getUsername().equals(friend.getUsername())) {
            return false;
        }
        // Prevent duplicate friendship.
        if (currentUser.getFriends().contains(friend)) {
            return false;
        }
        // Add friend (bidirectional friendship)
        currentUser.getFriends().add(friend);
        friend.getFriends().add(currentUser);
        userRepository.save(currentUser);
        userRepository.save(friend);
        return true;
    }

    // Retrieve the current user's friends, updating each friend's
    // 'completedCourses' from the CompletionRecord table.
    public Set<User> getFriendsForCurrentUser(Principal principal) {
        User currentUser = getCurrentUser(principal);
        Set<User> friends = currentUser.getFriends();

        updateCompletionCounts(friends);
        return friends;
    }

    // Get friend leaderboard: sorted by updated 'completedCourses' (descending)
    public List<User> getFriendLeaderboard(Principal principal) {
        Set<User> friends = getFriendsForCurrentUser(principal);

        // Convert to List and sort by 'completedCourses'
        return friends.stream()
                .sorted(Comparator.comparingInt(User::getCompletedCourses).reversed())
                .collect(Collectors.toList());
    }

    /**
     * Private helper method:
     * For each User in 'friends', fetch their real-time completion count from the DB,
     * then set user.completedCourses so that it displays accurately in the UI.
     */
    private void updateCompletionCounts(Set<User> friends) {
        if (friends.isEmpty()) return;

        // 1) Collect friend IDs
        List<Long> friendIds = friends.stream()
                .map(User::getId)
                .toList();

        // 2) Query the repository for actual completion counts
        List<GlobalLeaderboard> friendCompletions = userRepository.findLeaderboardByUserIds(friendIds);
        // Map from userId -> count
        Map<Long, Long> idToCount = friendCompletions.stream()
                .collect(Collectors.toMap(GlobalLeaderboard::getId, GlobalLeaderboard::getCompletionCount));

        // 3) Update each friend’s "completedCourses" in-memory (not persisted)
        for (User friend : friends) {
            long count = idToCount.getOrDefault(friend.getId(), 0L);
            friend.setCompletedCourses((int) count);
        }
    }
}
