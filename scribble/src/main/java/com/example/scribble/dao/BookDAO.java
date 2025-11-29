package com.example.scribble.dao;

import com.example.scribble.common.dto.AuthorDTO;
import com.example.scribble.common.dto.BookDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {

    public BookDTO findById(int bookId) throws SQLException {
        String sql = "SELECT book_id, title, genre, status, view_count, total_reads, description, cover_photo, created_at FROM books WHERE book_id = ?";
        try (Connection conn = db_connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, bookId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    BookDTO b = new BookDTO();
                    b.setBookId(rs.getInt("book_id"));
                    b.setTitle(rs.getString("title"));
                    b.setGenre(rs.getString("genre"));
                    b.setStatus(rs.getString("status"));
                    b.setViewCount(rs.getInt("view_count"));
                    b.setTotalReads(rs.getInt("total_reads"));
                    b.setDescription(rs.getString("description"));
                    b.setCoverPhoto(rs.getString("cover_photo"));
                    b.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
                    return b;
                }
            }
        }
        return null;
    }

    public List<AuthorDTO> listAuthors(int bookId) throws SQLException {
        String sql = "SELECT u.user_id, u.username, ba.role FROM book_authors ba JOIN users u ON ba.user_id = u.user_id WHERE ba.book_id = ?";
        List<AuthorDTO> list = new ArrayList<>();
        try (Connection conn = db_connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, bookId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    AuthorDTO a = new AuthorDTO();
                    a.setUserId(rs.getInt("user_id"));
                    a.setUsername(rs.getString("username"));
                    a.setRole(rs.getString("role"));
                    list.add(a);
                }
            }
        }
        return list;
    }

    public boolean isAuthorOrCoAuthor(int bookId, int userId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM book_authors WHERE book_id = ? AND user_id = ?";
        try (Connection conn = db_connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, bookId);
            ps.setInt(2, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt(1) > 0;
                return false;
            }
        }
    }

    public boolean isOwner(int bookId, int userId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM book_authors WHERE book_id = ? AND user_id = ? AND role = 'Owner'";
        try (Connection conn = db_connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, bookId);
            ps.setInt(2, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt(1) > 0;
                return false;
            }
        }
    }

    public boolean updateStatus(int bookId, String status) throws SQLException {
        String sql = "UPDATE books SET status = ? WHERE book_id = ?";
        try (Connection conn = db_connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, bookId);
            return ps.executeUpdate() > 0;
        }
    }
    private BookDTO mapRow(ResultSet rs) throws SQLException {
        BookDTO b = new BookDTO();

        b.setBookId(rs.getInt("book_id"));
        b.setTitle(rs.getString("title"));
        b.setGenre(rs.getString("genre"));
        b.setStatus(rs.getString("status"));
        b.setViewCount(rs.getInt("view_count"));
        b.setTotalReads(rs.getInt("total_reads"));
        b.setDescription(rs.getString("description"));
        b.setCoverPhoto(rs.getString("cover_photo"));

        Timestamp created = rs.getTimestamp("created_at");
        if (created != null) {
            b.setCreatedAt(created.toLocalDateTime());
        }

        Timestamp updated = rs.getTimestamp("updated_at");
        if (updated != null) {
            b.setUpdatedAt(updated.toLocalDateTime());
        }

        return b;
    }
    public List<BookDTO> listBooksByAuthor(int authorId) throws SQLException {
        String sql = "SELECT * FROM books WHERE author_id = ?";
        try (Connection conn = db_connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, authorId);
            try (ResultSet rs = ps.executeQuery()) {
                List<BookDTO> list = new ArrayList<>();
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
                return list;
            }
        }
    }

}
