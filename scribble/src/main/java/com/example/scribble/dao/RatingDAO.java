package com.example.scribble.dao;



import com.example.scribble.common.dto.CommentDTO;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class RatingDAO {
    public List<CommentDTO> getComments(int bookId) throws SQLException {
        String sql = "SELECT u.username, r.comment, r.user_id, r.rating_id, r.rating, r.book_id, r.created_at FROM ratings r JOIN users u ON r.user_id = u.user_id WHERE r.book_id = ? AND r.comment IS NOT NULL ORDER BY r.rating_id DESC";
        try (Connection conn = db_connect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, bookId);
            try (ResultSet rs = ps.executeQuery()) {
                List<CommentDTO> out = new ArrayList<>();
                while (rs.next()) {
                    CommentDTO c = new CommentDTO();
                    c.setRatingId(rs.getInt("rating_id"));
                    c.setUserId(rs.getInt("user_id"));
                    c.setUsername(rs.getString("username"));
                    c.setComment(rs.getString("comment"));
                    int r = rs.getInt("rating"); if (rs.wasNull()) c.setRating(null); else c.setRating(r);
                    c.setBookId(rs.getInt("book_id"));
                    Timestamp t = rs.getTimestamp("created_at"); if (t!=null) c.setCreatedAt(t.toLocalDateTime());
                    out.add(c);
                }
                return out;
            }
        }
    }
    public CommentDTO getUserComment(int bookId, int userId) throws SQLException {
        String sql = "SELECT u.username, r.comment, r.rating_id, r.rating, r.book_id, r.created_at FROM ratings r JOIN users u ON r.user_id = u.user_id WHERE r.book_id = ? AND r.user_id = ?";
        try (Connection conn = db_connect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, bookId); ps.setInt(2, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    CommentDTO c = new CommentDTO();
                    c.setRatingId(rs.getInt("rating_id"));
                    c.setUserId(userId);
                    c.setUsername(rs.getString("username"));
                    c.setComment(rs.getString("comment"));
                    int r = rs.getInt("rating"); if (rs.wasNull()) c.setRating(null); else c.setRating(r);
                    c.setBookId(rs.getInt("book_id"));
                    Timestamp t = rs.getTimestamp("created_at"); if (t!=null) c.setCreatedAt(t.toLocalDateTime());
                    return c;
                }
                return null;
            }
        }
    }


    public boolean upsertComment(int bookId, int userId, String comment, Integer rating) throws SQLException {
        String sql = "INSERT INTO ratings (book_id, user_id, comment, rating) VALUES (?, ?, ?, ?) ON DUPLICATE KEY UPDATE comment = VALUES(comment), rating = VALUES(rating)";
        try (Connection conn = db_connect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, bookId); ps.setInt(2, userId); ps.setString(3, comment);
            if (rating==null) ps.setNull(4, Types.INTEGER); else ps.setInt(4, rating);
            int rows = ps.executeUpdate(); return rows > 0;
        }
    }


    public boolean deleteRating(int ratingId, int userId) throws SQLException {
        String sql = "DELETE FROM ratings WHERE rating_id = ? AND user_id = ?";
        try (Connection conn = db_connect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, ratingId); ps.setInt(2, userId); return ps.executeUpdate() > 0;
        }
    }
    public List<CommentDTO> listComments(int bookId, int limit) throws SQLException {
        String sql = "SELECT r.rating_id, r.user_id, r.comment, r.rating, u.username, r.created_at FROM ratings r JOIN users u ON r.user_id = u.user_id WHERE r.book_id = ? AND r.comment IS NOT NULL ORDER BY r.rating_id DESC LIMIT ?";
        List<CommentDTO> list = new ArrayList<>();
        try (Connection conn = db_connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, bookId);
            ps.setInt(2, limit);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    CommentDTO c = new CommentDTO();
                    c.setRatingId(rs.getInt("rating_id"));
                    c.setUserId(rs.getInt("user_id"));
                    c.setComment(rs.getString("comment"));
                    c.setRating(rs.getInt("rating"));
                    c.setUsername(rs.getString("username"));
                    c.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
                    list.add(c);
                }
            }
        }
        return list;
    }
    public void upsertRating(int bookId, int userId, Integer rating, String comment) throws SQLException {
        String sql = "INSERT INTO ratings (book_id, user_id, rating, comment, created_at) VALUES (?, ?, ?, ?, CURRENT_TIMESTAMP) ON DUPLICATE KEY UPDATE rating = VALUES(rating), comment = VALUES(comment), created_at = CURRENT_TIMESTAMP";
        try (Connection conn = db_connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, bookId);
            ps.setInt(2, userId);
            if (rating == null) ps.setNull(3, Types.INTEGER);
            else ps.setInt(3, rating);
            ps.setString(4, comment);
            ps.executeUpdate();
        }
    }

    // deleteRatingByIdAndUser(ratingId, userId)
    public boolean deleteRatingByIdAndUser(int ratingId, int userId) throws SQLException {
        String sql = "DELETE FROM ratings WHERE rating_id = ? AND user_id = ?";
        try (Connection conn = db_connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, ratingId);
            ps.setInt(2, userId);
            return ps.executeUpdate() > 0;
        }
    }
}