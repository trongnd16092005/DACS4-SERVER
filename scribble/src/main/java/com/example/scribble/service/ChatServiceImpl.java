package com.example.scribble.service;

import com.example.scribble.common.api.IChatService;
import com.example.scribble.common.dto.ChatMessageDTO;
import com.example.scribble.common.dto.ChatRoomDTO;
import com.example.scribble.dao.ChatDAO;
import com.example.scribble.dao.UserDAO;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ChatServiceImpl extends UnicastRemoteObject implements IChatService {
    private static final Logger LOGGER = Logger.getLogger(ChatServiceImpl.class.getName());

    private final ChatDAO chatDao = new ChatDAO();
    private final UserDAO userDao = new UserDAO();

    public ChatServiceImpl() throws RemoteException {
        super();
    }

    @Override
    public ChatMessageDTO sendMessage(int roomId, int userId, String text) throws RemoteException {
        try {
            String username = userDao.findUsernameById(userId);
            return chatDao.insertMessage(roomId, userId, username, text);
        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "sendMessage failed", ex);
            throw new RemoteException("Failed to send message");
        }
    }

    @Override
    public List<ChatMessageDTO> listMessages(int roomId, int limit) throws RemoteException {
        try {
            return chatDao.listMessages(roomId, limit);
        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "listMessages failed", ex);
            throw new RemoteException("Failed to list messages");
        }
    }

    @Override
    public ChatRoomDTO createRoom(String roomName, int creatorUserId) throws RemoteException {
        try {
            return chatDao.createRoom(roomName, creatorUserId);
        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "createRoom failed", ex);
            throw new RemoteException("Failed to create room");
        }
    }

    @Override
    public List<ChatRoomDTO> listRooms() throws RemoteException {
        try {
            return chatDao.listRooms();
        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "listRooms failed", ex);
            throw new RemoteException("Failed to list rooms");
        }
    }

    @Override
    public boolean joinRoom(int roomId, int userId) throws RemoteException {
        try {
            return chatDao.addUserToRoom(roomId, userId);
        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "joinRoom failed", ex);
            throw new RemoteException("Failed to join room");
        }
    }

    @Override
    public boolean leaveRoom(int roomId, int userId) throws RemoteException {
        try {
            return chatDao.removeUserFromRoom(roomId, userId);
        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "leaveRoom failed", ex);
            throw new RemoteException("Failed to leave room");
        }
    }

    @Override
    public List<Integer> getActiveUsers(int roomId) throws RemoteException {
        try {
            return chatDao.listActiveUsers(roomId);
        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "getActiveUsers failed", ex);
            throw new RemoteException("Failed to get active users");
        }
    }
}
