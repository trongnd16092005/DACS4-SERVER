package com.example.scribble.dao;



import com.example.scribble.common.dto.UserDTO;


import java.sql.*;
import java.time.LocalDateTime;

public class UserDAO {

    public UserDTO findById(int userId) throws SQLException {
        String sql = "SELECT user_id, username, email, profile_picture, created_at, bio FROM users WHERE user_id = ?";
        try (Connection conn = db_connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapUser(rs);
                }
            }
        }
        return null;
    }

    public UserDTO findByUsername(String username) throws SQLException {
        String sql = "SELECT user_id, username, email, profile_picture, created_at, bio FROM users WHERE username = ?";
        try (Connection conn = db_connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapUser(rs);
            }
        }
        return null;
    }

    public UserDTO insertUser(String username, String email, String passwordHash, String profilePicture, String bio) throws SQLException {
        String sql = "INSERT INTO users (username, email, password_hash, profile_picture, created_at, bio) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = db_connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, username);
            ps.setString(2, email);
            ps.setString(3, passwordHash); // hashed externally
            ps.setString(4, profilePicture);
            ps.setTimestamp(5, Timestamp.valueOf(LocalDateTime.now()));
            ps.setString(6, bio);
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return findById(rs.getInt(1));
                } else throw new SQLException("No generated key for user");
            }
        }
    }

    public boolean updateProfile(int userId, String email, String profilePicture, String bio) throws SQLException {
        String sql = "UPDATE users SET email = ?, profile_picture = ?, bio = ? WHERE user_id = ?";
        try (Connection conn = db_connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            ps.setString(2, profilePicture);
            ps.setString(3, bio);
            ps.setInt(4, userId);
            return ps.executeUpdate() > 0;
        }
    }

    private UserDTO mapUser(ResultSet rs) throws SQLException {
        int id = rs.getInt("user_id");
        String username = rs.getString("username");
        String email = rs.getString("email");
        String pp = rs.getString("profile_picture");
        Timestamp ts = rs.getTimestamp("created_at");
        String bio = rs.getString("bio");
        return new UserDTO(id, username, email, pp, ts != null ? ts.toLocalDateTime() : null, bio);
    }
    public String findUsernameById(int userId) throws SQLException {
        String sql = "SELECT username FROM users WHERE user_id = ?";
        try (Connection conn = db_connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getString("username");
            }
        }
        return null;
    }
}
