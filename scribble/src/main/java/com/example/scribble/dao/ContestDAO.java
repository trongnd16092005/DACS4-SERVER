package com.example.scribble.dao;


import com.example.scribble.common.dto.ContestDTO;
import com.example.scribble.common.dto.ContestEntryDTO;
import com.example.scribble.common.dto.UserEntryDTO;
import com.example.scribble.common.dto.VoteDTO;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ContestDAO {

    public List<ContestDTO> listContests(String genre, boolean onlyActive) throws SQLException {
        String sql = "SELECT contest_id, title, genre, start_at, end_at, description FROM contests WHERE (? IS NULL OR genre = ?)";
        if (onlyActive) sql += " AND start_at <= ? AND end_at >= ?";
        List<ContestDTO> out = new ArrayList<>();
        try (Connection conn = db_connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, genre);
            ps.setString(2, genre);
            int idx = 3;
            if (onlyActive) {
                Timestamp now = Timestamp.valueOf(LocalDateTime.now());
                ps.setTimestamp(idx++, now);
                ps.setTimestamp(idx, now);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    ContestDTO c = new ContestDTO(
                            rs.getInt("contest_id"),
                            rs.getString("title"),
                            rs.getString("genre"),
                            rs.getTimestamp("start_at") != null ? rs.getTimestamp("start_at").toLocalDateTime() : null,
                            rs.getTimestamp("end_at") != null ? rs.getTimestamp("end_at").toLocalDateTime() : null,
                            rs.getString("description")
                    );
                    out.add(c);
                }
            }
        }
        return out;
    }

    public ContestDTO getContest(int contestId) throws SQLException {
        String sql = "SELECT contest_id, title, genre, start_at, end_at, description FROM contests WHERE contest_id = ?";
        try (Connection conn = db_connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, contestId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new ContestDTO(
                            rs.getInt("contest_id"),
                            rs.getString("title"),
                            rs.getString("genre"),
                            rs.getTimestamp("start_at") != null ? rs.getTimestamp("start_at").toLocalDateTime() : null,
                            rs.getTimestamp("end_at") != null ? rs.getTimestamp("end_at").toLocalDateTime() : null,
                            rs.getString("description")
                    );
                }
            }
        }
        return null;
    }

    public ContestEntryDTO insertEntry(int contestId, int userId, String title, String coverPhoto, Timestamp submissionTs) throws SQLException {
        String sql = "INSERT INTO contest_entries (contest_id, user_id, entry_title, cover_photo, submission_date) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = db_connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, contestId);
            ps.setInt(2, userId);
            ps.setString(3, title);
            ps.setString(4, coverPhoto);
            ps.setTimestamp(5, submissionTs != null ? submissionTs : Timestamp.valueOf(LocalDateTime.now()));
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    return findEntryById(id);
                } else throw new SQLException("No gen key for contest entry");
            }
        }
    }

    public ContestEntryDTO findEntryById(int entryId) throws SQLException {
        String sql = "SELECT ce.entry_id, ce.contest_id, ce.user_id, u.username, ce.entry_title, ce.cover_photo, ce.vote_count, ce.submission_date " +
                "FROM contest_entries ce JOIN users u ON ce.user_id = u.user_id WHERE ce.entry_id = ?";
        try (Connection conn = db_connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, entryId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapEntry(rs);
            }
        }
        return null;
    }

    public List<ContestEntryDTO> listTopEntriesForContest(int contestId, int limit) throws SQLException {
        String sql = "SELECT ce.entry_id, ce.contest_id, ce.user_id, u.username, ce.entry_title, ce.cover_photo, ce.vote_count, ce.submission_date " +
                "FROM contest_entries ce JOIN users u ON ce.user_id = u.user_id WHERE ce.contest_id = ? ORDER BY ce.vote_count DESC LIMIT ?";
        List<ContestEntryDTO> out = new ArrayList<>();
        try (Connection conn = db_connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, contestId);
            ps.setInt(2, limit);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) out.add(mapEntry(rs));
            }
        }
        return out;
    }

    private ContestEntryDTO mapEntry(ResultSet rs) throws SQLException {
        return new ContestEntryDTO(
                rs.getInt("entry_id"),
                rs.getInt("contest_id"),
                rs.getInt("user_id"),
                rs.getString("username"),
                rs.getString("entry_title"),
                rs.getString("cover_photo"),
                rs.getInt("vote_count"),
                rs.getTimestamp("submission_date") != null ? rs.getTimestamp("submission_date").toLocalDateTime() : null
        );
    }
    public boolean withdrawEntry(int entryId, int userId) throws SQLException {
        String sql = "DELETE FROM contest_entries WHERE entry_id = ? AND user_id = ?";
        try (Connection conn = db_connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, entryId);
            ps.setInt(2, userId);
            return ps.executeUpdate() > 0;
        }
    }
    public List<VoteDTO> listVotesByUser(int userId) throws SQLException {
        String sql = "SELECT cv.vote_id, cv.entry_id, cv.user_id, cv.voted_at FROM contest_votes cv WHERE cv.user_id = ? ORDER BY cv.voted_at DESC";
        List<VoteDTO> list = new ArrayList<>();
        try (Connection conn = db_connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    VoteDTO v = new VoteDTO();
                    v.setVoteId(rs.getInt("vote_id"));
                    v.setEntryId(rs.getInt("entry_id"));
                    v.setUserId(rs.getInt("user_id"));
                    v.setVotedAt(rs.getTimestamp("voted_at").toLocalDateTime());
                    list.add(v);
                }
            }
        }
        return list;
    }

    public boolean hasUserVoted(int entryId, int userId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM contest_votes WHERE entry_id = ? AND user_id = ?";
        try (Connection conn = db_connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, entryId);
            ps.setInt(2, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt(1) > 0;
                return false;
            }
        }
    }
    public List<UserEntryDTO> listEntriesByUser(int userId) throws SQLException {
        String sql = "SELECT ce.entry_id, ce.contest_id, ce.user_id, ce.entry_title, ce.cover_photo, ce.vote_count, ce.submission_date, c.name AS contest_name, c.genre, u.username FROM contest_entries ce JOIN contests c ON ce.contest_id = c.contest_id JOIN users u ON ce.user_id = u.user_id WHERE ce.user_id = ? ORDER BY ce.submission_date DESC";
        List<UserEntryDTO> list = new ArrayList<>();
        try (Connection conn = db_connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    UserEntryDTO e = new UserEntryDTO();
                    e.setEntryId(rs.getInt("entry_id"));
                    e.setContestId(rs.getInt("contest_id"));
                    e.setUserId(rs.getInt("user_id"));
                    e.setTitle(rs.getString("entry_title"));
                    e.setCoverPhoto(rs.getString("cover_photo"));
                    e.setVoteCount(rs.getInt("vote_count"));
                    e.setSubmissionDate(rs.getTimestamp("submission_date").toLocalDateTime());
                    e.setContestName(rs.getString("contest_name"));
                    e.setGenre(rs.getString("genre"));
                    e.setUsername(rs.getString("username"));
                    list.add(e);
                }
            }
        }
        return list;
    }
    public boolean voteEntry(int entryId, int voterUserId) throws SQLException {
        String insertVote = "INSERT INTO contest_votes (entry_id, user_id, voted_at) VALUES (?, ?, CURRENT_TIMESTAMP)";
        String updateCount = "UPDATE contest_entries SET vote_count = vote_count + 1 WHERE entry_id = ?";
        try (Connection conn = db_connect.getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement psIns = conn.prepareStatement(insertVote)) {
                psIns.setInt(1, entryId);
                psIns.setInt(2, voterUserId);
                psIns.executeUpdate();
            }
            try (PreparedStatement psUpd = conn.prepareStatement(updateCount)) {
                psUpd.setInt(1, entryId);
                psUpd.executeUpdate();
            }
            conn.commit();
            return true;
        } catch (SQLException ex) {
            throw ex;
        }
    }
    public List<ContestEntryDTO> getWeeklyResults(String genre, LocalDateTime start, LocalDateTime end, int limit) throws SQLException {
        String sql = "SELECT ce.entry_id, ce.entry_title, ce.user_id, ce.vote_count, ce.cover_photo, u.username FROM contest_entries ce JOIN contests c ON ce.contest_id = c.contest_id JOIN users u ON ce.user_id = u.user_id WHERE c.genre = ? AND ce.submission_date BETWEEN ? AND ? ORDER BY ce.vote_count DESC LIMIT ?";
        List<ContestEntryDTO> list = new ArrayList<>();
        try (Connection conn = db_connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, genre);
            ps.setTimestamp(2, Timestamp.valueOf(start));
            ps.setTimestamp(3, Timestamp.valueOf(end));
            ps.setInt(4, limit);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    ContestEntryDTO e = new ContestEntryDTO();
                    e.setEntryId(rs.getInt("entry_id"));
                    e.setUserId(rs.getInt("user_id"));
                    e.setVoteCount(rs.getInt("vote_count"));
                    e.setCoverPhoto(rs.getString("cover_photo"));
                    e.setUsername(rs.getString("username"));
                    list.add(e);
                }
            }
        }
        return list;
    }
}
