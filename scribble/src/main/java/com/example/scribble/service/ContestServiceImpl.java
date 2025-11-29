package com.example.scribble.service;

import com.example.scribble.common.api.IContestService;
import com.example.scribble.common.dto.ContestDTO;
import com.example.scribble.common.dto.ContestEntryDTO;
import com.example.scribble.dao.ContestDAO;
import com.example.scribble.dao.UserDAO;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ContestServiceImpl extends UnicastRemoteObject implements IContestService {
    private static final Logger LOGGER = Logger.getLogger(ContestServiceImpl.class.getName());

    private final ContestDAO contestDao = new ContestDAO();
    private final UserDAO userDao = new UserDAO();

    public ContestServiceImpl() throws RemoteException {
        super();
    }

    @Override
    public List<ContestDTO> listContests(String genre, boolean onlyActive) throws RemoteException {
        try {
            return contestDao.listContests(genre, onlyActive);
        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "listContests failed", ex);
            throw new RemoteException("Failed to list contests");
        }
    }

    @Override
    public ContestDTO getContest(int contestId) throws RemoteException {
        try {
            return contestDao.getContest(contestId);
        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "getContest failed", ex);
            throw new RemoteException("Failed to get contest");
        }
    }

    @Override
    public List<ContestEntryDTO> listEntries(int contestId, int limit) throws RemoteException {
        try {
            return contestDao.listTopEntriesForContest(contestId, limit);
        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "listEntries failed", ex);
            throw new RemoteException("Failed to list entries");
        }
    }

    @Override
    public ContestEntryDTO submitEntry(int contestId, int userId, String title, String coverPhoto, String contentUrl) throws RemoteException {
        try {
            if (userDao.findById(userId) == null) {
                throw new RemoteException("Invalid user");
            }
            return contestDao.insertEntry(contestId, userId, title, coverPhoto, Timestamp.valueOf(contentUrl));
        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "submitEntry failed", ex);
            throw new RemoteException("Failed to submit entry");
        }
    }

    @Override
    public boolean voteEntry(int entryId, int voterUserId) throws RemoteException {
        try {
            return contestDao.voteEntry(entryId, voterUserId);
        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "voteEntry failed", ex);
            throw new RemoteException("Failed to vote entry");
        }
    }

    @Override
    public List<ContestEntryDTO> getWeeklyResults(String genre, LocalDateTime start, LocalDateTime end, int limit) throws RemoteException {
        try {
            return contestDao.getWeeklyResults(genre, start, end, limit);
        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "getWeeklyResults failed", ex);
            throw new RemoteException("Failed to get weekly results");
        }
    }
}
