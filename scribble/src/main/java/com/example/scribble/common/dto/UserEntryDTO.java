package com.example.scribble.common.dto;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * DTO representing a contest entry submitted by a specific user.
 * Used by IUserContestService.listUserEntries(userId).
 */
public class UserEntryDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private int entryId;            // contest_entries.entry_id
    private int contestId;          // contest_id
    private int userId;             // author
    private String title;           // entry_title
    private String coverPhoto;      // cover_photo
    private int voteCount;          // vote_count
    private LocalDateTime submissionDate; // submission_date

    private String contestName;     // contests.name (JOIN)
    private String genre;           // contests.genre (JOIN)
    private String username;        // user.username (JOIN)

    public UserEntryDTO() {}

    public UserEntryDTO(
            int entryId,
            int contestId,
            int userId,
            String title,
            String coverPhoto,
            int voteCount,
            LocalDateTime submissionDate,
            String contestName,
            String genre,
            String username
    ) {
        this.entryId = entryId;
        this.contestId = contestId;
        this.userId = userId;
        this.title = title;
        this.coverPhoto = coverPhoto;
        this.voteCount = voteCount;
        this.submissionDate = submissionDate;
        this.contestName = contestName;
        this.genre = genre;
        this.username = username;
    }

    // --------------------
    // Getters & Setters
    // --------------------
    public int getEntryId() {
        return entryId;
    }

    public void setEntryId(int entryId) {
        this.entryId = entryId;
    }

    public int getContestId() {
        return contestId;
    }

    public void setContestId(int contestId) {
        this.contestId = contestId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCoverPhoto() {
        return coverPhoto;
    }

    public void setCoverPhoto(String coverPhoto) {
        this.coverPhoto = coverPhoto;
    }

    public int getVoteCount() {
        return voteCount;
    }

    public void setVoteCount(int voteCount) {
        this.voteCount = voteCount;
    }

    public LocalDateTime getSubmissionDate() {
        return submissionDate;
    }

    public void setSubmissionDate(LocalDateTime submissionDate) {
        this.submissionDate = submissionDate;
    }

    public String getContestName() {
        return contestName;
    }

    public void setContestName(String contestName) {
        this.contestName = contestName;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    // --------------------
    // toString / equals / hash
    // --------------------
    @Override
    public String toString() {
        return "UserEntryDTO{" +
                "entryId=" + entryId +
                ", contestId=" + contestId +
                ", userId=" + userId +
                ", title='" + title + '\'' +
                ", voteCount=" + voteCount +
                ", submissionDate=" + submissionDate +
                ", contestName='" + contestName + '\'' +
                ", genre='" + genre + '\'' +
                ", username='" + username + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof UserEntryDTO)) return false;
        UserEntryDTO that = (UserEntryDTO) o;
        return entryId == that.entryId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(entryId);
    }
}
