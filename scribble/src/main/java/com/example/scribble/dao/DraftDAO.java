package com.example.scribble.dao;

import com.example.scribble.common.dto.DraftDTO;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DraftDAO {

    /**
     * Trả về danh sách draft của một book do author cụ thể.
     */
    public List<DraftDTO> listDrafts(int bookId, int authorId) throws SQLException {
        String sql = "SELECT draft_id, book_id, author_id, chapter_number, content, created_at " +
                "FROM draft_chapters WHERE book_id = ? AND author_id = ? ORDER BY chapter_number";

        List<DraftDTO> out = new ArrayList<>();
        try (Connection conn = db_connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, bookId);
            ps.setInt(2, authorId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    DraftDTO d = new DraftDTO();
                    d.setDraftId(rs.getInt("draft_id"));
                    d.setBookId(rs.getInt("book_id"));
                    d.setAuthorId(rs.getInt("author_id"));
                    d.setChapterNumber(rs.getInt("chapter_number"));
                    d.setContent(rs.getString("content"));
                    d.setCreatedAt(rs.getTimestamp("created_at"));
                    out.add(d);
                }
            }
        }
        return out;
    }

    /**
     * Lấy max chapter_number.
     */
    public int getMaxDraftChapterNumber(int bookId) throws SQLException {
        String sql = "SELECT IFNULL(MAX(chapter_number), 0) AS mx FROM draft_chapters WHERE book_id = ?";
        try (Connection conn = db_connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, bookId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt("mx");
            }
        }
        return 0;
    }

    /**
     * Lấy draft chi tiết.
     */
    public DraftDTO getDraftById(int draftId) throws SQLException {
        String sql = "SELECT draft_id, book_id, author_id, chapter_number, content, created_at " +
                "FROM draft_chapters WHERE draft_id = ?";

        try (Connection conn = db_connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, draftId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    DraftDTO d = new DraftDTO();
                    d.setDraftId(rs.getInt("draft_id"));
                    d.setBookId(rs.getInt("book_id"));
                    d.setAuthorId(rs.getInt("author_id"));
                    d.setChapterNumber(rs.getInt("chapter_number"));
                    d.setContent(rs.getString("content"));
                    d.setCreatedAt(rs.getTimestamp("created_at"));
                    return d;
                }
            }
        }
        return null;
    }

    /**
     * Dùng trong BookServiceImpl: listDraftsForBookAndUser(bookId, userId)
     */
    public List<DraftDTO> listDraftsForBookAndUser(int bookId, int userId) throws SQLException {

        String sql = "SELECT draft_id, chapter_number, content, created_at " +
                "FROM draft_chapters WHERE book_id = ? AND author_id = ? ORDER BY chapter_number";

        List<DraftDTO> list = new ArrayList<>();

        try (Connection conn = db_connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, bookId);
            ps.setInt(2, userId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    DraftDTO d = new DraftDTO();
                    d.setDraftId(rs.getInt("draft_id"));
                    d.setChapterNumber(rs.getInt("chapter_number"));
                    d.setContent(rs.getString("content"));
                    d.setCreatedAt(rs.getTimestamp("created_at"));
                    list.add(d);
                }
            }
        }

        return list;
    }
}
