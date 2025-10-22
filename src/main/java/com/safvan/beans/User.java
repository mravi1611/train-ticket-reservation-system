package com.safvan.beans;

import javax.persistence.*;

import com.safvan.constants.UserRole;

/**
 * User class represents a user in the system.
 *
 * This class contains information about the user, such as username, password,
 * role, sessionId, and profile.
 * 
 * Getters and setters are manually defined to avoid dependency on Lombok.
 * 
 * Author: Safvan
 * Version: 1.0
 * Since: 1.0
 */
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "user_id")
    private Integer userId;

    private String username;

    private String password;

    @Enumerated(EnumType.STRING)
    private UserRole role;

    @Column(name = "session_id")
    private String sessionId;

    @OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    @JoinColumn(name = "profile_id")
    private UserProfile userProfile;

    // Constructors
    public User() {}

    public User(Integer userId, String username, String password, UserRole role, String sessionId, UserProfile userProfile) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.role = role;
        this.sessionId = sessionId;
        this.userProfile = userProfile;
    }

    // Getters and Setters
    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public UserRole getRole() {
        return role;
    }

    public void setRole(UserRole role) {
        this.role = role;
    }

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public UserProfile getUserProfile() {
        return userProfile;
    }

    public void setUserProfile(UserProfile userProfile) {
        this.userProfile = userProfile;
    }
}
