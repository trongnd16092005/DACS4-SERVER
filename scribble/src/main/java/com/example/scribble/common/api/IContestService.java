package com.example.scribble.common.api;

import com.example.scribble.common.dto.ContestDTO;
import com.example.scribble.common.dto.ContestEntryDTO;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.time.LocalDateTime;
import java.util.List;

/**
 * RMI API for contests and entries.
 */
public interface IContestService extends Remote {
    List<ContestDTO> listContests(String genre, boolean onlyActive) throws RemoteException;
    ContestDTO getContest(int contestId) throws RemoteException;
    List<ContestEntryDTO> listEntries(int contestId, int limit) throws RemoteException;
    ContestEntryDTO submitEntry(int contestId, int userId, String title, String coverPhoto, String contentUrl) throws RemoteException;
    boolean voteEntry(int entryId, int voterUserId) throws RemoteException;
    List<ContestEntryDTO> getWeeklyResults(String genre, LocalDateTime start, LocalDateTime end, int limit) throws RemoteException;
}
