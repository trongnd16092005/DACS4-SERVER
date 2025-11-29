package com.example.scribble.dao;

import com.example.scribble.common.dto.CollabInviteDTO;
import com.example.scribble.dao.db_connect;


import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;


public class CollabDAO {
    private static final Logger LOGGER = Logger.getLogger(CollabDAO.class.getName());


    public List<CollabInviteDTO> listSentInvites(int userId) throws SQLException {
        String sql = "SELECT ci.invite_id, ci.book_id, ci.inviter_id, ci.invitee_email, ci.status, ci.message, b.title, b.cover_photo, u.username, u.email, u.profile_picture, ci.created_at " +
                "FROM collaboration_invites ci LEFT JOIN books b ON ci.book_id = b.book_id LEFT JOIN users u ON ci.inviter_id = u.user_id " +
                "WHERE ci.inviter_id = ? ORDER BY ci.created_at DESC";
        List<CollabInviteDTO> list = new ArrayList<>();
        try (Connection conn = db_connect.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, userId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    CollabInviteDTO dto = mapRow(rs);
                    list.add(dto);
                }
            }
        }
        return list;
    }

    public boolean updateInviteStatus(int inviteId, String status) throws SQLException {
        String sql = "UPDATE collaboration_invites SET status = ? WHERE invite_id = ?";
        try (Connection conn = db_connect.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, status);
            stmt.setInt(2, inviteId);
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean addCoAuthor(int bookId, int userId) throws SQLException {
        String check = "SELECT 1 FROM book_authors WHERE book_id = ? AND user_id = ?";
        String insert = "INSERT INTO book_authors (book_id, user_id, role, created_at) VALUES (?, ?, 'Co-Author', NOW())";
        String updateUser = "UPDATE users SET works_created_count = works_created_count + 1 WHERE user_id = ?";
        try (Connection conn = db_connect.getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement ps = conn.prepareStatement(check)) {
                ps.setInt(1, bookId);
                ps.setInt(2, userId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) return false; // already co-author
                }
            }
            try (PreparedStatement ins = conn.prepareStatement(insert)) {
                ins.setInt(1, bookId);
                ins.setInt(2, userId);
                ins.executeUpdate();
            }
            try (PreparedStatement up = conn.prepareStatement(updateUser)) {
                up.setInt(1, userId);
                up.executeUpdate();
            }
            conn.commit();
            return true;
        } catch (SQLException e) {
            throw e;
        }
    }


    public List<CollabInviteDTO> listReceivedInvites(int userId) throws SQLException {
        String sql = "SELECT ci.invite_id, ci.book_id, ci.inviter_id, ci.invitee_email, ci.status, ci.message, b.title, b.cover_photo, u.username, u.email, u.profile_picture, ci.created_at " +
                "FROM collaboration_invites ci JOIN users u ON ci.inviter_id = u.user_id LEFT JOIN books b ON ci.book_id = b.book_id " +
                "WHERE ci.invitee_email = (SELECT email FROM users WHERE user_id = ?) ORDER BY ci.created_at DESC";
        List<CollabInviteDTO> list = new ArrayList<>();
        try (Connection conn = db_connect.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, userId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    CollabInviteDTO dto = mapRow(rs);
                    list.add(dto);
                }
            }
        }
        return list;
    }


    public boolean deleteInvite(int inviteId) throws SQLException {
        String sql = "DELETE FROM collaboration_invites WHERE invite_id = ?";
        try (Connection conn = db_connect.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, inviteId);
            int rows = stmt.executeUpdate();
            return rows > 0;
        }
    }


    public boolean updateInviteMessage(int inviteId, String message) throws SQLException {
        String sql = "UPDATE collaboration_invites SET message = ? WHERE invite_id = ?";
        try (Connection conn = db_connect.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, message);
            stmt.setInt(2, inviteId);
            return stmt.executeUpdate() > 0;
        }
    }
public boolean removeCoAuthor(int bookId, int userId) throws SQLException {
    String delete = "DELETE FROM book_authors WHERE book_id = ? AND user_id = ? AND role = 'Co-Author'";
    String updateUser = "UPDATE users SET works_created_count = GREATEST(works_created_count - 1, 0) WHERE user_id = ?";
    try (Connection conn = db_connect.getConnection()) {
        conn.setAutoCommit(false);
        try (PreparedStatement del = conn.prepareStatement(delete)) {
            del.setInt(1, bookId);
            del.setInt(2, userId);
            int r = del.executeUpdate();
            if (r > 0) {
                try (PreparedStatement up = conn.prepareStatement(updateUser)) {
                    up.setInt(1, userId);
                    up.executeUpdate();
                }
            }
        }
        conn.commit();
        return true;
    }
}


public CollabInviteDTO getInviteDetails(int inviteId) throws SQLException {
    String sql = "SELECT ci.invite_id, ci.book_id, ci.inviter_id, ci.invitee_email, ci.status, ci.message, b.title, b.cover_photo, u.username, u.email, u.profile_picture, ci.created_at " +
            "FROM collaboration_invites ci JOIN users u ON ci.inviter_id = u.user_id LEFT JOIN books b ON ci.book_id = b.book_id WHERE ci.invite_id = ?";
    try (Connection conn = db_connect.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setInt(1, inviteId);
        try (ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) return mapRow(rs);
        }
    }
    return null;
}


private CollabInviteDTO mapRow(ResultSet rs) throws SQLException {
    CollabInviteDTO dto = new CollabInviteDTO();
    dto.setInviteId(rs.getInt("invite_id"));
    dto.setBookId(rs.getInt("book_id"));
    dto.setInviterId(rs.getInt("inviter_id"));
    dto.setInviteeEmail(rs.getString("invitee_email"));
    dto.setStatus(rs.getString("status"));
    dto.setMessage(rs.getString("message"));
    dto.setTitle(rs.getString("title"));
    dto.setCoverPhoto(rs.getString("cover_photo"));
    dto.setUsername(rs.getString("username"));
    dto.setEmail(rs.getString("email"));
    dto.setProfilePicture(rs.getString("profile_picture"));
    Timestamp ts = rs.getTimestamp("created_at");
    if (ts != null) dto.setCreatedAt(ts.toLocalDateTime());
    return dto;
}
}

