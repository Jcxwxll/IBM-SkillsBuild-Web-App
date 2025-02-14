package com.group13.skillsbuildapp.model;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;
import java.util.Base64;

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

    @Column(nullable = false)
    private String role;

    //user profile management
    @Column(length = 500)
    private String bio;
    private String preferredLearningTopic;

    /**
     * Storing raw image data as a BLOB in the DB.
     */
    @Lob
    private byte[] profilePicture;  // This is your BLOB column

    /**
     * Convenience method to return a Base64-encoded version of the BLOB.
     * Useful for embedding in an <img> data URI.
     */
    @Transient
    public String getProfilePictureBase64() {
        if (profilePicture == null || profilePicture.length == 0) {
            return null;
        }
        return Base64.getEncoder().encodeToString(profilePicture);
    }

    // A constructor for new user creation
    public User(String name, String email, String password, String role) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.emptyList();
    }

    @Override
    public String getUsername() {
        return email;
    }

    @Override
    public boolean isAccountNonExpired() { return true; }
    @Override
    public boolean isAccountNonLocked() { return true; }
    @Override
    public boolean isCredentialsNonExpired() { return true; }
    @Override
    public boolean isEnabled() { return true; }
}

