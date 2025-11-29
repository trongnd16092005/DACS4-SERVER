package com.example.scribble.common.api;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;
import com.example.scribble.common.dto.*;

/**
 * RMI API for book-reading features. Methods should be kept coarse-grained enough
 * to avoid many small RMI calls from the UI.
 */
public interface IBookService extends Remote {
    BookDTO getBookDetails(int bookId) throws RemoteException;
    List<AuthorDTO> getAuthors(int bookId) throws RemoteException;

    /**
     * List chapters for a book (ordered). Use pagination if many chapters.
     */
    List<ChapterDTO> listChapters(int bookId) throws RemoteException;

    /**
     * List drafts for a book visible to a given user (author/co-author or own drafts).
     */
    List<DraftDTO> listDrafts(int bookId, int userId) throws RemoteException;

    List<CommentDTO> getComments(int bookId) throws RemoteException;
    CommentDTO getUserComment(int bookId, int userId) throws RemoteException;

    /**
     * Add or update comment/rating. If rating is null only comment is updated.
     * Return true if success.
     */
    boolean addOrUpdateComment(int bookId, int userId, String comment, Integer rating) throws RemoteException;

    /**
     * Delete comment/rating by ratingId if userId is owner of the rating.
     */
    boolean deleteComment(int ratingId, int userId) throws RemoteException;

    /**
     * Record a visit (updates/creates book_visits and increments view_count if new).
     */
    boolean recordVisit(int bookId, int userId) throws RemoteException;

    /**
     * Save reading status (Reading, Completed, Dropped, SavedForLater).
     */
    boolean saveReadingStatus(int bookId, int userId, String status) throws RemoteException;

    boolean isAuthorOrCoAuthor(int bookId, int userId) throws RemoteException;
    boolean isOwner(int bookId, int userId) throws RemoteException;

    int getFirstChapterId(int bookId) throws RemoteException;
    int getNextChapterNumber(int bookId) throws RemoteException;

    /**
     * Update book status (Ongoing, Complete, Hiatus). Only owner allowed.
     */
    boolean updateStatus(int bookId, String status, int userId) throws RemoteException;

    /**
     * Create collaboration invite (stores invite record). inviteCode should be unique.
     */
    boolean createCollaborationInvite(int bookId, int inviterId, String ownerEmail, String message, String inviteCode) throws RemoteException;

    /* ------------------ NEW METHODS ADDED ------------------ */

    /**
     * Fetch author (user) info by userId.
     * Implement on server to return AuthorDTO (or null if not found).
     */
    AuthorDTO getAuthorById(int userId) throws RemoteException;

    /**
     * List books for a given author (userId).
     * Implementations should return an empty list if the author has no books.
     */
    List<BookDTO> listBooksByAuthor(int userId) throws RemoteException;
}
