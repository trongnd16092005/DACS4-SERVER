package com.example.scribble.service;

import com.example.scribble.common.api.IBookService;
import com.example.scribble.common.dto.*;
import com.example.scribble.dao.*;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class BookServiceImpl extends UnicastRemoteObject implements IBookService {
    private static final Logger LOGGER = Logger.getLogger(BookServiceImpl.class.getName());

    private final BookDAO bookDao = new BookDAO();
    private final ChapterDAO chapterDao = new ChapterDAO();
    private final DraftDAO draftDao = new DraftDAO();
    private final RatingDAO ratingDao = new RatingDAO();
    private final VisitDAO visitDao = new VisitDAO();
    private final ReadingListDAO readingListDao = new ReadingListDAO();
    private final CollaborationDAO collaborationDao = new CollaborationDAO();
    private final UserDAO userDao = new UserDAO();

    public BookServiceImpl() throws RemoteException {
        super();
    }

    @Override
    public BookDTO getBookDetails(int bookId) throws RemoteException {
        try {
            return bookDao.findById(bookId);
        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "getBookDetails failed for bookId=" + bookId, ex);
            throw new RemoteException("Failed to fetch book details");
        }
    }

    @Override
    public List<AuthorDTO> getAuthors(int bookId) throws RemoteException {
        try {
            return bookDao.listAuthors(bookId);
        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "getAuthors failed for bookId=" + bookId, ex);
            throw new RemoteException("Failed to fetch authors");
        }
    }

    @Override
    public List<ChapterDTO> listChapters(int bookId) throws RemoteException {
        try {
            return chapterDao.listByBook(bookId);
        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "listChapters failed for bookId=" + bookId, ex);
            throw new RemoteException("Failed to list chapters");
        }
    }

    @Override
    public List<DraftDTO> listDrafts(int bookId, int userId) throws RemoteException {
        try {
            return draftDao.listDraftsForBookAndUser(bookId, userId);
        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "listDrafts failed", ex);
            throw new RemoteException("Failed to list drafts");
        }
    }

    @Override
    public List<CommentDTO> getComments(int bookId) throws RemoteException {
        try {
            return ratingDao.listComments(bookId, 1000);
        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "getComments failed", ex);
            throw new RemoteException("Failed to fetch comments");
        }
    }

    @Override
    public CommentDTO getUserComment(int bookId, int userId) throws RemoteException {
        try {
            return ratingDao.getUserComment(bookId, userId);
        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "getUserComment failed", ex);
            throw new RemoteException("Failed to fetch user comment");
        }
    }

    @Override
    public boolean addOrUpdateComment(int bookId, int userId, String comment, Integer rating) throws RemoteException {
        try {
            if (rating != null && bookDao.isAuthorOrCoAuthor(bookId, userId)) {
                LOGGER.info("Author attempted to rate own book: userId=" + userId + " bookId=" + bookId);
                return false;
            }
            ratingDao.upsertRating(bookId, userId, rating, comment);
            return true;
        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "addOrUpdateComment failed", ex);
            throw new RemoteException("Failed to add/update comment");
        }
    }

    @Override
    public boolean deleteComment(int ratingId, int userId) throws RemoteException {
        try {
            return ratingDao.deleteRatingByIdAndUser(ratingId, userId);
        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "deleteComment failed", ex);
            throw new RemoteException("Failed to delete comment");
        }
    }

    @Override
    public boolean recordVisit(int bookId, int userId) throws RemoteException {
        try {
            visitDao.insertOrUpdateVisit(userId, bookId);
            return true;
        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "recordVisit failed", ex);
            throw new RemoteException("Failed to record visit");
        }
    }

    @Override
    public boolean saveReadingStatus(int bookId, int userId, String status) throws RemoteException {
        try {
            readingListDao.upsertReadingStatus(userId, bookId, status);
            return true;
        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "saveReadingStatus failed", ex);
            throw new RemoteException("Failed to save reading status");
        }
    }

    @Override
    public boolean isAuthorOrCoAuthor(int bookId, int userId) throws RemoteException {
        try {
            return bookDao.isAuthorOrCoAuthor(bookId, userId);
        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "isAuthorOrCoAuthor failed", ex);
            throw new RemoteException("Failed to check author/co-author");
        }
    }

    @Override
    public boolean isOwner(int bookId, int userId) throws RemoteException {
        try {
            return bookDao.isOwner(bookId, userId);
        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "isOwner failed", ex);
            throw new RemoteException("Failed to check owner");
        }
    }

    @Override
    public int getFirstChapterId(int bookId) throws RemoteException {
        try {
            return chapterDao.getFirstChapterId(bookId);
        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "getFirstChapterId failed", ex);
            throw new RemoteException("Failed to get first chapter");
        }
    }

    @Override
    public int getNextChapterNumber(int bookId) throws RemoteException {
        try {
            return chapterDao.getNextChapterNumber(bookId);
        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "getNextChapterNumber failed", ex);
            throw new RemoteException("Failed to get next chapter number");
        }
    }

    @Override
    public boolean updateStatus(int bookId, String status, int userId) throws RemoteException {
        try {
            if (!bookDao.isOwner(bookId, userId)) {
                LOGGER.warning("Unauthorized status update attempt userId=" + userId);
                return false;
            }
            return bookDao.updateStatus(bookId, status);
        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "updateStatus failed", ex);
            throw new RemoteException("Failed to update status");
        }
    }

    @Override
    public boolean createCollaborationInvite(int bookId, int inviterId, String ownerEmail, String message, String inviteCode) throws RemoteException {
        try {
            if (userDao.findById(inviterId) == null) {
                LOGGER.warning("createCollaborationInvite invalid inviterId=" + inviterId);
                return false;
            }
            collaborationDao.insertInvite(bookId, inviterId, ownerEmail, inviteCode, message);
            return true;
        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "createCollaborationInvite failed", ex);
            throw new RemoteException("Failed to create collaboration invite");
        }
    }

    @Override
    public AuthorDTO getAuthorById(int userId) throws RemoteException {
        return null;
    }

    @Override
    public List<BookDTO> listBooksByAuthor(int authorId) throws RemoteException {
        try {
            return bookDao.listBooksByAuthor(authorId);
        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "listBooksByAuthor failed for authorId=" + authorId, ex);
            throw new RemoteException("Failed to list books by author");
        }
    }

}
