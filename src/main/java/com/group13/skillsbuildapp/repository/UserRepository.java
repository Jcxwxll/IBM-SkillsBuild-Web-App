package com.group13.skillsbuildapp.repository;

import com.group13.skillsbuildapp.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

    // NEW: find by resetToken
    Optional<User> findByResetToken(String resetToken);
}

