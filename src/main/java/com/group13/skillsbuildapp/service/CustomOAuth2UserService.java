package com.group13.skillsbuildapp.service;

import com.group13.skillsbuildapp.model.User;
import com.group13.skillsbuildapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.oauth2.client.userinfo.*;
import org.springframework.security.oauth2.core.*;
import org.springframework.security.oauth2.core.user.*;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class CustomOAuth2UserService implements OAuth2UserService<OAuth2UserRequest, OAuth2User> {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    @Autowired
    public CustomOAuth2UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
        // For storing a placeholder password
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest)
            throws OAuth2AuthenticationException {

        // Delegate to the default service to fetch user info from GitHub
        OAuth2UserService<OAuth2UserRequest, OAuth2User> delegate =
                new DefaultOAuth2UserService();
        OAuth2User oAuth2User = delegate.loadUser(userRequest);

        // Extract attributes from GitHub’s user API response
        Map<String, Object> attributes = oAuth2User.getAttributes();
        // Common GitHub attributes: "login", "id", "name", "email", "avatar_url", etc.
        String githubLogin = (String) attributes.get("login"); // GitHub username
        String githubEmail = (String) attributes.get("email"); // Possibly null if private
        if (githubEmail == null) {
            // If the GitHub user's email is private or not returned,
            // you might fallback to a placeholder or prompt them to update
            githubEmail = githubLogin + "@github.com";
        }

        // See if user already exists in local DB by this email
        Optional<User> existingOpt = userRepository.findByEmail(githubEmail);
        User localUser;
        if (existingOpt.isPresent()) {
            // If found, reuse the existing local user
            localUser = existingOpt.get();
        } else {
            // Otherwise, create a new local user
            localUser = new User();
            localUser.setName((githubLogin != null) ? githubLogin : "GitHubUser");
            localUser.setEmail(githubEmail);
            // Set a placeholder password, because they will log in via GitHub
            localUser.setPassword(passwordEncoder.encode("GITHUB_OAUTH_USER"));
            userRepository.save(localUser);
        }

        // Return an OAuth2User with at least one authority (ROLE_USER)
        // 'login' is used here as the principal's "username" attribute.
        return new DefaultOAuth2User(
                Collections.singletonList(new SimpleGrantedAuthority("ROLE_USER")),
                attributes,
                "login"
        );
    }
}
