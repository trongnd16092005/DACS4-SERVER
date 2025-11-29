package com.example.scribble.common.dto;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

public class ContestDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private int contestId;
    private String title;
    private String genre;
    private LocalDateTime startAt;
    private LocalDateTime endAt;
    private String description;

    public ContestDTO() {}

    public ContestDTO(int contestId, String title, String genre, LocalDateTime startAt, LocalDateTime endAt, String description) {
        this.contestId = contestId;
        this.title = title;
        this.genre = genre;
        this.startAt = startAt;
        this.endAt = endAt;
        this.description = description;
    }

    public int getContestId() { return contestId; }
    public void setContestId(int contestId) { this.contestId = contestId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public LocalDateTime getStartAt() { return startAt; }
    public void setStartAt(LocalDateTime startAt) { this.startAt = startAt; }

    public LocalDateTime getEndAt() { return endAt; }
    public void setEndAt(LocalDateTime endAt) { this.endAt = endAt; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    @Override
    public String toString() {
        return "ContestDTO{" +
                "contestId=" + contestId +
                ", title='" + title + '\'' +
                ", genre='" + genre + '\'' +
                ", startAt=" + startAt +
                ", endAt=" + endAt +
                ", description='" + description + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        ContestDTO that = (ContestDTO) o;
        return contestId == that.contestId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(contestId);
    }
}
