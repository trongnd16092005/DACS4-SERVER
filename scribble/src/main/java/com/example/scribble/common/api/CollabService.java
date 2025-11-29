package com.example.scribble.common.api;

import com.example.scribble.common.dto.CollabInviteDTO;


import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;


public interface CollabService extends Remote {
    List<CollabInviteDTO> listSentInvites(int userId) throws RemoteException;
    List<CollabInviteDTO> listReceivedInvites(int userId) throws RemoteException;
    boolean deleteInvite(int inviteId) throws RemoteException;
    boolean updateInviteMessage(int inviteId, String message) throws RemoteException;
    boolean updateInviteStatus(int inviteId, String newStatus) throws RemoteException;
    boolean addCoAuthor(int bookId, int userId) throws RemoteException;
    boolean removeCoAuthor(int bookId, int userId) throws RemoteException;
    CollabInviteDTO getInviteDetails(int inviteId) throws RemoteException;
}