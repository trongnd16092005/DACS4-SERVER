package com.example.scribble.common.dto;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

public class ContestEntryDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private int entryId;
    private int contestId;
    private int userId;
    private String username;
    private String entryTitle;
    private String coverPhoto;
    private int voteCount;
    private LocalDateTime submissionDate;

    public ContestEntryDTO() {}

    public ContestEntryDTO(int entryId, int contestId, int userId, String username, String entryTitle,
                           String coverPhoto, int voteCount, LocalDateTime submissionDate) {
        this.entryId = entryId;
        this.contestId = contestId;
        this.userId = userId;
        this.username = username;
        this.entryTitle = entryTitle;
        this.coverPhoto = coverPhoto;
        this.voteCount = voteCount;
        this.submissionDate = submissionDate;
    }

    public int getEntryId() { return entryId; }
    public void setEntryId(int entryId) { this.entryId = entryId; }

    public int getContestId() { return contestId; }
    public void setContestId(int contestId) { this.contestId = contestId; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEntryTitle() { return entryTitle; }
    public void setEntryTitle(String entryTitle) { this.entryTitle = entryTitle; }

    public String getCoverPhoto() { return coverPhoto; }
    public void setCoverPhoto(String coverPhoto) { this.coverPhoto = coverPhoto; }

    public int getVoteCount() { return voteCount; }
    public void setVoteCount(int voteCount) { this.voteCount = voteCount; }

    public LocalDateTime getSubmissionDate() { return submissionDate; }
    public void setSubmissionDate(LocalDateTime submissionDate) { this.submissionDate = submissionDate; }

    @Override
    public String toString() {
        return "ContestEntryDTO{" +
                "entryId=" + entryId +
                ", contestId=" + contestId +
                ", userId=" + userId +
                ", username='" + username + '\'' +
                ", entryTitle='" + entryTitle + '\'' +
                ", coverPhoto='" + coverPhoto + '\'' +
                ", voteCount=" + voteCount +
                ", submissionDate=" + submissionDate +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        ContestEntryDTO that = (ContestEntryDTO) o;
        return entryId == that.entryId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(entryId);
    }
}
