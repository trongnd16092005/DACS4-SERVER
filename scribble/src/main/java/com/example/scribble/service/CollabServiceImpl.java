package com.example.scribble.service;



import com.example.scribble.common.api.CollabService;
import com.example.scribble.common.dto.CollabInviteDTO;
import com.example.scribble.dao.CollabDAO;


import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Logger;


public class CollabServiceImpl extends UnicastRemoteObject implements CollabService {
    private static final Logger LOGGER = Logger.getLogger(CollabServiceImpl.class.getName());
    private final CollabDAO dao;


    public CollabServiceImpl() throws RemoteException {
        super();
        this.dao = new CollabDAO();
    }


    @Override
    public List<CollabInviteDTO> listSentInvites(int userId) throws RemoteException {
        try {
            return dao.listSentInvites(userId);
        } catch (SQLException e) {
            LOGGER.severe("listSentInvites SQL: " + e.getMessage());
            throw new RemoteException(e.getMessage(), e);
        }
    }


    @Override
    public List<CollabInviteDTO> listReceivedInvites(int userId) throws RemoteException {
        try {
            return dao.listReceivedInvites(userId);
        } catch (SQLException e) {
            LOGGER.severe("listReceivedInvites SQL: " + e.getMessage());
            throw new RemoteException(e.getMessage(), e);
        }
    }


    @Override
    public boolean deleteInvite(int inviteId) throws RemoteException {
        try {
            return dao.deleteInvite(inviteId);
        } catch (SQLException e) {
            LOGGER.severe("deleteInvite SQL: " + e.getMessage());
            throw new RemoteException(e.getMessage(), e);
        }
    }


    @Override
    public boolean updateInviteMessage(int inviteId, String message) throws RemoteException {
        try {
            return dao.updateInviteMessage(inviteId, message);
        } catch (SQLException e) {
            LOGGER.severe("updateInviteMessage SQL: " + e.getMessage());
            throw new RemoteException(e.getMessage(), e);
        }
    }


    @Override
    public boolean updateInviteStatus(int inviteId, String newStatus) throws RemoteException {
        try {
            return dao.updateInviteStatus(inviteId, newStatus);
        } catch (SQLException e) {
            LOGGER.severe("updateInviteStatus SQL: " + e.getMessage());
            throw new RemoteException(e.getMessage(), e);
        }
    }


        @Override
        public boolean addCoAuthor(int bookId, int userId) throws RemoteException {
        try { return dao.addCoAuthor(bookId, userId); }
        catch (SQLException e) { LOGGER.severe("addCoAuthor SQL: " + e.getMessage()); throw new RemoteException(e.getMessage(), e); }
    }


        @Override
        public boolean removeCoAuthor ( int bookId, int userId) throws RemoteException {
            try {
                return dao.removeCoAuthor(bookId, userId);
            } catch (SQLException e) {
                LOGGER.severe("removeCoAuthor SQL: " + e.getMessage());
                throw new RemoteException(e.getMessage(), e);
            }
        }


        @Override
        public CollabInviteDTO getInviteDetails ( int inviteId) throws RemoteException {
            try {
                return dao.getInviteDetails(inviteId);
            } catch (SQLException e) {
                LOGGER.severe("getInviteDetails SQL: " + e.getMessage());
                throw new RemoteException(e.getMessage(), e);
            }
        }
    }
