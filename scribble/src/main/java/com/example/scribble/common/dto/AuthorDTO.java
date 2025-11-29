package com.example.scribble.common.dto;

import java.io.Serializable;
import java.sql.Timestamp;

/**
 * DTO for author / user summary used by client & server.
 */
public class AuthorDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private int userId;
    private String username;
    private String email;
    private String profilePicture; // filename or path used by client to load avatar
    private Timestamp createdAt;
    private String role; // Owner, Co-Author, etc.

    public AuthorDTO() {}

    public AuthorDTO(int userId, String username, String email, String profilePicture, Timestamp createdAt, String role) {
        this.userId = userId;
        this.username = username;
        this.email = email;
        this.profilePicture = profilePicture;
        this.createdAt = createdAt;
        this.role = role;
    }

    // ----- getters -----
    public int getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getProfilePicture() {
        return profilePicture;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public String getRole() {
        return role;
    }

    // ----- setters -----
    public void setUserId(int userId) {
        this.userId = userId;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setProfilePicture(String profilePicture) {
        this.profilePicture = profilePicture;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
