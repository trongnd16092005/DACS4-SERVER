package com.example.scribble.common.dto;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

public class VisitDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private int visitId;
    private int userId;
    private int bookId;
    private LocalDateTime visitedAt;
    private String ipAddress;     // optional
    private String userAgent;     // optional
    private String referrer;      // optional

    public VisitDTO() {}

    public VisitDTO(int visitId, int userId, int bookId, LocalDateTime visitedAt,
                    String ipAddress, String userAgent, String referrer) {
        this.visitId = visitId;
        this.userId = userId;
        this.bookId = bookId;
        this.visitedAt = visitedAt;
        this.ipAddress = ipAddress;
        this.userAgent = userAgent;
        this.referrer = referrer;
    }

    // Getters / Setters
    public int getVisitId() { return visitId; }
    public void setVisitId(int visitId) { this.visitId = visitId; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public int getBookId() { return bookId; }
    public void setBookId(int bookId) { this.bookId = bookId; }

    public LocalDateTime getVisitedAt() { return visitedAt; }
    public void setVisitedAt(LocalDateTime visitedAt) { this.visitedAt = visitedAt; }

    public String getIpAddress() { return ipAddress; }
    public void setIpAddress(String ipAddress) { this.ipAddress = ipAddress; }

    public String getUserAgent() { return userAgent; }
    public void setUserAgent(String userAgent) { this.userAgent = userAgent; }

    public String getReferrer() { return referrer; }
    public void setReferrer(String referrer) { this.referrer = referrer; }

    @Override
    public String toString() {
        return "VisitDTO{" +
                "visitId=" + visitId +
                ", userId=" + userId +
                ", bookId=" + bookId +
                ", visitedAt=" + visitedAt +
                ", ipAddress='" + ipAddress + '\'' +
                ", userAgent='" + userAgent + '\'' +
                ", referrer='" + referrer + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        VisitDTO visitDTO = (VisitDTO) o;
        return visitId == visitDTO.visitId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(visitId);
    }
}
