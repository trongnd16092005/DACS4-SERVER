package com.example.scribble.dao;

import java.sql.*;


public class ReadingListDAO {
    public boolean saveReadingStatus(int bookId, int userId, String status) throws SQLException {
        String sql = "INSERT INTO reading_list (reader_id, listed_book_id, reading_status) VALUES (?, ?, ?) ON DUPLICATE KEY UPDATE reading_status = VALUES(reading_status)";
        try (Connection conn = db_connect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId); ps.setInt(2, bookId); ps.setString(3, status);
            return ps.executeUpdate() > 0;
        }
    }
    public void upsertReadingStatus(int userId, int bookId, String status) throws SQLException {
        String sql = "INSERT INTO reading_list (reader_id, listed_book_id, reading_status, created_at) VALUES (?, ?, ?, CURRENT_TIMESTAMP) ON DUPLICATE KEY UPDATE reading_status = VALUES(reading_status)";
        try (Connection conn = db_connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setInt(2, bookId);
            ps.setString(3, status);
            ps.executeUpdate();
        }
    }
}