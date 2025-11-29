package com.example.scribble.common.api;

import com.example.scribble.common.dto.UserEntryDTO;
import com.example.scribble.common.dto.VoteDTO;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

/**
 * RMI API for user-specific contest operations.
 */
public interface IUserService extends Remote {
    List<UserEntryDTO> listUserEntries(int userId) throws RemoteException;
    boolean withdrawEntry(int entryId, int userId) throws RemoteException;
    List<VoteDTO> listUserVotes(int userId) throws RemoteException;
    boolean hasVoted(int entryId, int userId) throws RemoteException;
}
