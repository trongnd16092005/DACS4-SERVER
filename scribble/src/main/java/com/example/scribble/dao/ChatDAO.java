package com.example.scribble.dao;

import com.example.scribble.common.dto.ChatMessageDTO;
import com.example.scribble.common.dto.ChatRoomDTO;


import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ChatDAO {

    // Insert a message and return created DTO
    public ChatMessageDTO insertMessage(int roomId, int userId, String username, String text) throws SQLException {
        String sql = "INSERT INTO chat_messages (room_id, user_id, username, text, sent_at) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = db_connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            Timestamp now = Timestamp.valueOf(LocalDateTime.now());
            ps.setInt(1, roomId);
            ps.setInt(2, userId);
            ps.setString(3, username);
            ps.setString(4, text);
            ps.setTimestamp(5, now);
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    return new ChatMessageDTO(id, roomId, userId, username, text, now.toLocalDateTime());
                } else {
                    throw new SQLException("No generated key for chat message");
                }
            }
        }
    }

    // List recent messages for a room
    public List<ChatMessageDTO> listMessages(int roomId, int limit) throws SQLException {
        String sql = "SELECT message_id, room_id, user_id, username, text, sent_at FROM chat_messages WHERE room_id = ? ORDER BY sent_at DESC LIMIT ?";
        List<ChatMessageDTO> out = new ArrayList<>();
        try (Connection conn = db_connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, roomId);
            ps.setInt(2, limit);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    out.add(mapMessage(rs));
                }
            }
        }
        return out;
    }

    // Create a room
    public ChatRoomDTO createRoom(String roomName, int creatorUserId) throws SQLException {
        String sql = "INSERT INTO chat_rooms (room_name, creator_user_id, created_at) VALUES (?, ?, ?)";
        try (Connection conn = db_connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, roomName);
            ps.setInt(2, creatorUserId);
            ps.setTimestamp(3, Timestamp.valueOf(LocalDateTime.now()));
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    return new ChatRoomDTO(id, roomName, creatorUserId);
                } else throw new SQLException("No generated key for chat room");
            }
        }
    }

    // List rooms
    public List<ChatRoomDTO> listRooms() throws SQLException {
        String sql = "SELECT room_id, room_name, creator_user_id FROM chat_rooms ORDER BY room_id DESC";
        List<ChatRoomDTO> out = new ArrayList<>();
        try (Connection conn = db_connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) out.add(new ChatRoomDTO(rs.getInt("room_id"), rs.getString("room_name"), rs.getInt("creator_user_id")));
        }
        return out;
    }

    // helpers
    private ChatMessageDTO mapMessage(ResultSet rs) throws SQLException {
        int id = rs.getInt("message_id");
        int roomId = rs.getInt("room_id");
        int userId = rs.getInt("user_id");
        String username = rs.getString("username");
        String text = rs.getString("text");
        Timestamp ts = rs.getTimestamp("sent_at");
        return new ChatMessageDTO(id, roomId, userId, username, text, ts != null ? ts.toLocalDateTime() : null);
    }
    public boolean addUserToRoom(int roomId, int userId) throws SQLException {
        String sql = "INSERT IGNORE INTO chat_room_users (room_id, user_id, joined_at) VALUES (?, ?, CURRENT_TIMESTAMP)";
        try (Connection conn = db_connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, roomId);
            ps.setInt(2, userId);
            return ps.executeUpdate() > 0;
        }
    }
    public boolean removeUserFromRoom(int roomId, int userId) throws SQLException {
        String sql = "DELETE FROM chat_room_users WHERE room_id = ? AND user_id = ?";
        try (Connection conn = db_connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, roomId);
            ps.setInt(2, userId);
            return ps.executeUpdate() > 0;
        }
    }

    public List<Integer> listActiveUsers(int roomId) throws SQLException {
        String sql = "SELECT user_id FROM chat_room_users WHERE room_id = ?";
        List<Integer> list = new ArrayList<>();
        try (Connection conn = db_connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, roomId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(rs.getInt("user_id"));
            }
        }
        return list;
    }
}
