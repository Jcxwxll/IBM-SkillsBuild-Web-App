package com.group13.skillsbuildapp.repository;

import com.group13.skillsbuildapp.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

    // NEW: find by resetToken
    Optional<User> findByResetToken(String resetToken);

    // NEW: find by username (using email as the username field)
    @Query("SELECT u FROM User u WHERE u.email = ?1")
    Optional<User> findByUsername(String username);
}
