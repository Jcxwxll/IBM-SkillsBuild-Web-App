package com.group13.skillsbuildapp.repository;

import com.group13.skillsbuildapp.model.User;
import com.group13.skillsbuildapp.dto.GlobalLeaderboard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
import java.util.Optional;


public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

    // lists all users and how many courses each user has completed
    @Query("SELECT new com.group13.skillsbuildapp.dto.GlobalLeaderboard(u.name, COUNT(cr.completionDate)) " +
            "FROM User u LEFT JOIN CompletionRecord cr ON u.email = cr.username " +
            "GROUP BY u.id, u.name " +
            "ORDER BY COUNT(cr.completionDate) DESC")

    // makes this query into a function that can be reused throughout the code
    List<GlobalLeaderboard> findGlobalLeaderboard();
}