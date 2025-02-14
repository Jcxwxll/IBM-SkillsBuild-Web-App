package com.group13.skillsbuildapp.model;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;

/**
 * Represents a user in the system.
 * Now includes 'bio' and 'preferredLearningTopic' for profile customization.
 */
@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    // Role field (e.g., "ROLE_USER" or "ROLE_ADMIN")
    @Column(nullable = false)
    private String role;

    // New profile fields
    @Column(length = 500)
    private String bio;

    private String preferredLearningTopic;

    // A convenient constructor for new user creation
    public User(String name, String email, String password, String role) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // If you want roles to work properly, you could return:
        // return Collections.singletonList(new SimpleGrantedAuthority(role));
        // For now, an empty set is fine if you haven't fully set up role-based security.
        return Collections.emptyList();
    }

    @Override
    public String getUsername() {
        // Spring Security uses this for authentication (your 'email' is the username).
        return email;
    }

    // UserDetails interface stubs:
    @Override
    public boolean isAccountNonExpired() { return true; }
    @Override
    public boolean isAccountNonLocked() { return true; }
    @Override
    public boolean isCredentialsNonExpired() { return true; }
    @Override
    public boolean isEnabled() { return true; }
}

