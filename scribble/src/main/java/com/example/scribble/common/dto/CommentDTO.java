package com.example.scribble.common.dto;

import java.io.Serializable;
import java.time.LocalDateTime;


public class CommentDTO implements Serializable {
    private static final long serialVersionUID = 1L;
    private int ratingId;
    private int bookId;
    private int userId;
    private String username;
    private String comment;
    private Integer rating;
    private LocalDateTime createdAt;
    public CommentDTO() {}
    public int getRatingId() { return ratingId; }
    public void setRatingId(int ratingId) { this.ratingId = ratingId; }
    public int getBookId() { return bookId; }
    public void setBookId(int bookId) { this.bookId = bookId; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }
    public Integer getRating() { return rating; }
    public void setRating(Integer rating) { this.rating = rating; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}