package com.example.scribble.common.dto;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

public class ChatMessageDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private int messageId;
    private int roomId;
    private int userId;
    private String username;
    private String text;
    private LocalDateTime sentAt;

    public ChatMessageDTO() {}

    public ChatMessageDTO(int messageId, int roomId, int userId, String username, String text, LocalDateTime sentAt) {
        this.messageId = messageId;
        this.roomId = roomId;
        this.userId = userId;
        this.username = username;
        this.text = text;
        this.sentAt = sentAt;
    }

    public int getMessageId() { return messageId; }
    public void setMessageId(int messageId) { this.messageId = messageId; }

    public int getRoomId() { return roomId; }
    public void setRoomId(int roomId) { this.roomId = roomId; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getText() { return text; }
    public void setText(String text) { this.text = text; }

    public LocalDateTime getSentAt() { return sentAt; }
    public void setSentAt(LocalDateTime sentAt) { this.sentAt = sentAt; }

    @Override
    public String toString() {
        return "ChatMessageDTO{" +
                "messageId=" + messageId +
                ", roomId=" + roomId +
                ", userId=" + userId +
                ", username='" + username + '\'' +
                ", text='" + text + '\'' +
                ", sentAt=" + sentAt +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        ChatMessageDTO that = (ChatMessageDTO) o;
        return messageId == that.messageId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(messageId);
    }
}
