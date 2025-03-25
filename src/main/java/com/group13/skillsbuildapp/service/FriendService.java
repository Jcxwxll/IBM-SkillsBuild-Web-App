package com.group13.skillsbuildapp.service;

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

    // Retrieve the current user's friends.
    public Set<User> getFriendsForCurrentUser(Principal principal) {
        return getCurrentUser(principal).getFriends();
    }

    // Get friend leaderboard: sorted list of friends by number of completed courses (descending)
    public List<User> getFriendLeaderboard(Principal principal) {
        return getFriendsForCurrentUser(principal).stream()
                .sorted(Comparator.comparingInt(User::getCompletedCourses).reversed())
                .collect(Collectors.toList());
    }
}
