package com.example.scribble.dao;

import java.sql.*;


public class CollaborationDAO {
    public boolean createInvite(int bookId, int inviterId, String ownerEmail, String inviteCode, String message) throws SQLException {
        String sql = "INSERT INTO collaboration_invites (book_id, inviter_id, invitee_email, invite_code, message) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = db_connect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, bookId); ps.setInt(2, inviterId); ps.setString(3, ownerEmail); ps.setString(4, inviteCode); ps.setString(5, message);
            return ps.executeUpdate() > 0;
        }
    }
    public void insertInvite(int bookId, int inviterId, String ownerEmail, String inviteCode, String message) throws SQLException {
        String sql = "INSERT INTO collaboration_invites (book_id, inviter_id, invitee_email, invite_code, message, created_at) VALUES (?, ?, ?, ?, ?, CURRENT_TIMESTAMP)";
        try (Connection conn = db_connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, bookId);
            ps.setInt(2, inviterId);
            ps.setString(3, ownerEmail);
            ps.setString(4, inviteCode);
            ps.setString(5, message);
            ps.executeUpdate();
        }
    }
}