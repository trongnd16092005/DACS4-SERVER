package com.example.scribble.common.api;

import com.example.scribble.common.dto.ChatMessageDTO;
import com.example.scribble.common.dto.ChatRoomDTO;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

/**
 * RMI API for chat features.
 */
public interface IChatService extends Remote {
    ChatMessageDTO sendMessage(int roomId, int userId, String text) throws RemoteException;
    List<ChatMessageDTO> listMessages(int roomId, int limit) throws RemoteException;
    ChatRoomDTO createRoom(String roomName, int creatorUserId) throws RemoteException;
    List<ChatRoomDTO> listRooms() throws RemoteException;
    boolean joinRoom(int roomId, int userId) throws RemoteException;
    boolean leaveRoom(int roomId, int userId) throws RemoteException;
    List<Integer> getActiveUsers(int roomId) throws RemoteException;
}
