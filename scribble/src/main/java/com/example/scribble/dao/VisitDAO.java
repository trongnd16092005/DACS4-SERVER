package com.example.scribble.dao;

import java.sql.*;


public class VisitDAO {
    public boolean recordVisit(int bookId, int userId) throws SQLException {
        try (Connection conn = db_connect.getConnection()) {
            String check = "SELECT visit_id FROM book_visits WHERE user_id = ? AND book_id = ?";
            try (PreparedStatement ps = conn.prepareStatement(check)) {
                ps.setInt(1, userId); ps.setInt(2, bookId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        String upd = "UPDATE book_visits SET visited_at = CURRENT_TIMESTAMP WHERE user_id = ? AND book_id = ?";
                        try (PreparedStatement u = conn.prepareStatement(upd)) { u.setInt(1, userId); u.setInt(2, bookId); u.executeUpdate(); }
                        return true;
                    } else {
                        String ins = "INSERT INTO book_visits (user_id, book_id, visited_at) VALUES (?, ?, CURRENT_TIMESTAMP)";
                        try (PreparedStatement insPs = conn.prepareStatement(ins)) { insPs.setInt(1, userId); insPs.setInt(2, bookId); insPs.executeUpdate(); }
                        String viewUp = "UPDATE books SET view_count = view_count + 1 WHERE book_id = ?";
                        try (PreparedStatement v = conn.prepareStatement(viewUp)) { v.setInt(1, bookId); v.executeUpdate(); }
                        return true;
                    }
                }
            }
        }
    }
    public void insertOrUpdateVisit(int userId, int bookId) throws SQLException {
        String check = "SELECT visit_id FROM book_visits WHERE user_id = ? AND book_id = ?";
        String insert = "INSERT INTO book_visits (user_id, book_id, visited_at) VALUES (?, ?, CURRENT_TIMESTAMP)";
        String update = "UPDATE book_visits SET visited_at = CURRENT_TIMESTAMP WHERE user_id = ? AND book_id = ?";
        String updateView = "UPDATE books SET view_count = view_count + 1 WHERE book_id = ?";

        try (Connection conn = db_connect.getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement psCheck = conn.prepareStatement(check)) {
                psCheck.setInt(1, userId);
                psCheck.setInt(2, bookId);
                try (ResultSet rs = psCheck.executeQuery()) {
                    if (rs.next()) {
                        try (PreparedStatement psUpd = conn.prepareStatement(update)) {
                            psUpd.setInt(1, userId);
                            psUpd.setInt(2, bookId);
                            psUpd.executeUpdate();
                        }
                    } else {
                        try (PreparedStatement psIns = conn.prepareStatement(insert)) {
                            psIns.setInt(1, userId);
                            psIns.setInt(2, bookId);
                            psIns.executeUpdate();
                        }
                        try (PreparedStatement psView = conn.prepareStatement(updateView)) {
                            psView.setInt(1, bookId);
                            psView.executeUpdate();
                        }
                    }
                }
            }
            conn.commit();
        }
    }
}