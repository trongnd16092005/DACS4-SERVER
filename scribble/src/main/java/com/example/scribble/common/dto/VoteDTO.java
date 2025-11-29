package com.example.scribble.common.dto;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

public class VoteDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private int voteId;
    private int entryId;
    private int userId;
    private LocalDateTime votedAt;

    public VoteDTO() {}

    public VoteDTO(int voteId, int entryId, int userId, LocalDateTime votedAt) {
        this.voteId = voteId;
        this.entryId = entryId;
        this.userId = userId;
        this.votedAt = votedAt;
    }

    public int getVoteId() { return voteId; }
    public void setVoteId(int voteId) { this.voteId = voteId; }

    public int getEntryId() { return entryId; }
    public void setEntryId(int entryId) { this.entryId = entryId; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public LocalDateTime getVotedAt() { return votedAt; }
    public void setVotedAt(LocalDateTime votedAt) { this.votedAt = votedAt; }

    @Override
    public String toString() {
        return "VoteDTO{" +
                "voteId=" + voteId +
                ", entryId=" + entryId +
                ", userId=" + userId +
                ", votedAt=" + votedAt +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        VoteDTO voteDTO = (VoteDTO) o;
        return voteId == voteDTO.voteId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(voteId);
    }
}
