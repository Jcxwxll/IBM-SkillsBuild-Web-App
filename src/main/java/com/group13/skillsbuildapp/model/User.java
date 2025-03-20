package com.group13.skillsbuildapp.model;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Base64;
import java.util.Collection;
import java.util.Collections;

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

    // This field can be "USER", "ADMIN", etc.
    @Column(nullable = false)
    private String role;

    // For user profile management
    @Column(length = 500)
    private String bio;
    private String preferredLearningTopic;

    // Storing raw image data as a BLOB in the DB
    @Lob
    private byte[] profilePicture;

    // Token for password reset (if needed)
    @Column(name = "reset_token")
    private String resetToken;

    // Constructor for new user creation
    public User(String name, String email, String password, String role) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    // Return the image as a Base64-encoded string (for displaying on the front-end)
    @Transient
    public String getProfilePictureBase64() {
        if (profilePicture == null || profilePicture.length == 0) {
            return null;
        }
        return Base64.getEncoder().encodeToString(profilePicture);
    }

    // UserDetails overrides

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // Convert role to "ROLE_USER" or "ROLE_ADMIN" for Spring Security
        return Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + this.role));
    }

    @Override
    public String getUsername() {
        return email;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
