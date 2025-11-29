package com.example.scribble.dao;

import com.example.scribble.common.dto.ChapterDTO;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class ChapterDAO {
    public List<ChapterDTO> listChapters(int bookId) throws SQLException {
        String sql = "SELECT chapter_id, book_id, author_id, chapter_number FROM chapters WHERE book_id = ? ORDER BY chapter_number";
        try (Connection conn = db_connect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, bookId);
            try (ResultSet rs = ps.executeQuery()) {
                List<ChapterDTO> out = new ArrayList<>();
                while (rs.next()) {
                    ChapterDTO c = new ChapterDTO();
                    c.setChapterId(rs.getInt("chapter_id"));
                    c.setBookId(rs.getInt("book_id"));
                    c.setAuthorId(rs.getInt("author_id"));
                    c.setChapterNumber(rs.getInt("chapter_number"));
                    out.add(c);
                }
                return out;
            }
        }
    }


    public int getFirstChapterId(int bookId) throws SQLException {
        String sql = "SELECT chapter_id FROM chapters WHERE book_id = ? ORDER BY chapter_number LIMIT 1";
        try (Connection conn = db_connect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, bookId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt("chapter_id");
                return -1;
            }
        }
    }


    public int getMaxChapterNumber(int bookId) throws SQLException {
        String sql = "SELECT IFNULL(MAX(chapter_number),0) as mx FROM chapters WHERE book_id = ?";
        try (Connection conn = db_connect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, bookId);
            try (ResultSet rs = ps.executeQuery()) { if (rs.next()) return rs.getInt("mx"); return 0; }
        }
    }
    public int getNextChapterNumber(int bookId) throws SQLException {
        String sql = "SELECT GREATEST(IFNULL(MAX(chapter_number),0), (SELECT IFNULL(MAX(chapter_number),0) FROM draft_chapters WHERE book_id = ?)) + 1 AS next_chapter FROM chapters WHERE book_id = ?";
        try (Connection conn = db_connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, bookId);
            ps.setInt(2, bookId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt("next_chapter");
            }
        }
        return 1;
    }
    public List<ChapterDTO> listByBook(int bookId) throws SQLException {
        String sql = "SELECT chapter_id, book_id, author_id, chapter_number FROM chapters WHERE book_id = ? ORDER BY chapter_number";
        List<ChapterDTO> list = new ArrayList<>();
        try (Connection conn = db_connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, bookId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    ChapterDTO c = new ChapterDTO();
                    c.setChapterId(rs.getInt("chapter_id"));
                    c.setBookId(rs.getInt("book_id"));
                    // Some DB schemas may use 'author_id' or 'user_id' for chapter author.
                    // If your schema uses a different column name, change accordingly.
                    try {
                        c.setAuthorId(rs.getInt("author_id"));
                    } catch (SQLException ignore) {
                        // If author_id column does not exist, leave default 0
                    }
                    c.setChapterNumber(rs.getInt("chapter_number"));
                    list.add(c);
                }
            }
        }
        return list;
    }
}