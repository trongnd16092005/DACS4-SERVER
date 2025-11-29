package com.example.scribble.common.dto;

import java.io.Serializable;
import java.time.LocalDateTime;
public class CollabInviteDTO implements Serializable {
    private static final long serialVersionUID = 1L;


private int inviteId;
private int bookId;
private int inviterId;
private String inviteeEmail;
private String status;
private String message;
private String title;
private String coverPhoto;
private String username;
private String email;
private String profilePicture;
private LocalDateTime createdAt;


public CollabInviteDTO() {}


// getters
public int getInviteId() { return inviteId; }
public int getBookId() { return bookId; }
public int getInviterId() { return inviterId; }
public String getInviteeEmail() { return inviteeEmail; }
public String getStatus() { return status; }
public String getMessage() { return message; }
public String getTitle() { return title; }
public String getCoverPhoto() { return coverPhoto; }
public String getUsername() { return username; }
public String getEmail() { return email; }
public String getProfilePicture() { return profilePicture; }
public LocalDateTime getCreatedAt() { return createdAt; }


// setters
public void setInviteId(int inviteId) { this.inviteId = inviteId; }
public void setBookId(int bookId) { this.bookId = bookId; }
public void setInviterId(int inviterId) { this.inviterId = inviterId; }
public void setInviteeEmail(String inviteeEmail) { this.inviteeEmail = inviteeEmail; }
public void setStatus(String status) { this.status = status; }
public void setMessage(String message) { this.message = message; }
public void setTitle(String title) { this.title = title; }
public void setCoverPhoto(String coverPhoto) { this.coverPhoto = coverPhoto; }
public void setUsername(String username) { this.username = username; }
public void setEmail(String email) { this.email = email; }
public void setProfilePicture(String profilePicture) { this.profilePicture = profilePicture; }
public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}

