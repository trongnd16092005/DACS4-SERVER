package com.example.scribble.dao;

import com.example.scribble.common.dto.AuthorDTO;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AuthorDAO {

    /**
     * Lấy danh sách tác giả (owner + co-authors) cho một book
     */
    public List<AuthorDTO> getAuthorsForBook(int bookId) throws SQLException {
        String sql = "SELECT u.user_id, u.username, u.email, u.profile_picture, u.created_at, ba.role " +
                "FROM book_authors ba " +
                "JOIN users u ON ba.user_id = u.user_id " +
                "WHERE ba.book_id = ? ORDER BY ba.role DESC, u.username";
        try (Connection conn = db_connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, bookId);
            try (ResultSet rs = ps.executeQuery()) {
                List<AuthorDTO> out = new ArrayList<>();
                while (rs.next()) {
                    AuthorDTO a = new AuthorDTO();
                    a.setUserId(rs.getInt("user_id"));
                    a.setUsername(rs.getString("username"));
                    a.setEmail(rs.getString("email"));
                    a.setProfilePicture(rs.getString("profile_picture"));
                    a.setCreatedAt(rs.getTimestamp("created_at"));
                    a.setRole(rs.getString("role"));
                    out.add(a);
                }
                return out;
            }
        }
    }

    /**
     * Lấy thông tin tác giả theo id (dùng khi cần hiển thị profile riêng)
     */
    public AuthorDTO getAuthorById(int authorId) throws SQLException {
        String sql = "SELECT user_id, username, email, profile_picture, created_at FROM users WHERE user_id = ?";
        try (Connection conn = db_connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, authorId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    AuthorDTO a = new AuthorDTO();
                    a.setUserId(rs.getInt("user_id"));
                    a.setUsername(rs.getString("username"));
                    a.setEmail(rs.getString("email"));
                    a.setProfilePicture(rs.getString("profile_picture"));
                    a.setCreatedAt(rs.getTimestamp("created_at"));
                    a.setRole(rs.getString("role"));
                    // role không có trong bảng users (role là trong book_authors)
                    return a;
                }
                return null;
            }
        }
    }

    /**
     * Kiểm tra user có phải là author hoặc co-author của book hay không
     */
    public boolean isAuthorOrCoAuthor(int bookId, int userId) throws SQLException {
        String sql = "SELECT COUNT(*) as cnt FROM book_authors WHERE book_id = ? AND user_id = ?";
        try (Connection conn = db_connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, bookId);
            ps.setInt(2, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt("cnt") > 0;
                return false;
            }
        }
    }

    /**
     * Kiểm tra user có phải Owner của book hay không
     */
    public boolean isOwner(int bookId, int userId) throws SQLException {
        String sql = "SELECT COUNT(*) as cnt FROM book_authors WHERE book_id = ? AND user_id = ? AND role = 'Owner'";
        try (Connection conn = db_connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, bookId);
            ps.setInt(2, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt("cnt") > 0;
                return false;
            }
        }
    }
}
