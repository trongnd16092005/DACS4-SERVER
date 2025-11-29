package com.example.scribble.service;

import com.example.scribble.common.api.IUserService;
import com.example.scribble.common.dto.UserEntryDTO;
import com.example.scribble.common.dto.VoteDTO;
import com.example.scribble.dao.ContestDAO;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class UserContestServiceImpl extends UnicastRemoteObject implements IUserService {
    private static final Logger LOGGER = Logger.getLogger(UserContestServiceImpl.class.getName());
    private final ContestDAO contestDao = new ContestDAO();

    public UserContestServiceImpl() throws RemoteException {
        super();
    }

    @Override
    public List<UserEntryDTO> listUserEntries(int userId) throws RemoteException {
        try {
            return contestDao.listEntriesByUser(userId);
        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "listUserEntries failed", ex);
            throw new RemoteException("Failed to list user entries");
        }
    }

    @Override
    public boolean withdrawEntry(int entryId, int userId) throws RemoteException {
        try {
            return contestDao.withdrawEntry(entryId, userId);
        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "withdrawEntry failed", ex);
            throw new RemoteException("Failed to withdraw entry");
        }
    }

    @Override
    public List<VoteDTO> listUserVotes(int userId) throws RemoteException {
        try {
            return contestDao.listVotesByUser(userId);
        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "listUserVotes failed", ex);
            throw new RemoteException("Failed to list votes");
        }
    }

    @Override
    public boolean hasVoted(int entryId, int userId) throws RemoteException {
        try {
            return contestDao.hasUserVoted(entryId, userId);
        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "hasVoted failed", ex);
            throw new RemoteException("Failed to check vote status");
        }
    }
}
