package com.example.scribble.common.dto;

import java.io.Serializable;
import java.util.Objects;

public class ChatRoomDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private int roomId;
    private String roomName;
    private int creatorUserId;

    public ChatRoomDTO() {}

    public ChatRoomDTO(int roomId, String roomName, int creatorUserId) {
        this.roomId = roomId;
        this.roomName = roomName;
        this.creatorUserId = creatorUserId;
    }

    public int getRoomId() { return roomId; }
    public void setRoomId(int roomId) { this.roomId = roomId; }

    public String getRoomName() { return roomName; }
    public void setRoomName(String roomName) { this.roomName = roomName; }

    public int getCreatorUserId() { return creatorUserId; }
    public void setCreatorUserId(int creatorUserId) { this.creatorUserId = creatorUserId; }

    @Override
    public String toString() {
        return "ChatRoomDTO{" +
                "roomId=" + roomId +
                ", roomName='" + roomName + '\'' +
                ", creatorUserId=" + creatorUserId +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        ChatRoomDTO that = (ChatRoomDTO) o;
        return roomId == that.roomId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(roomId);
    }
}
