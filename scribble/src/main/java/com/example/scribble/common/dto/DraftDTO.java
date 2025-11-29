package com.example.scribble.common.dto;

import java.io.Serializable;
import java.sql.Timestamp;

public class DraftDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private int draftId;
    private int bookId;
    private int authorId;
    private int chapterNumber;
    private String content;          // NEW
    private Timestamp createdAt;     // NEW

    public DraftDTO() {}

    public int getDraftId() { return draftId; }
    public void setDraftId(int draftId) { this.draftId = draftId; }

    public int getBookId() { return bookId; }
    public void setBookId(int bookId) { this.bookId = bookId; }

    public int getAuthorId() { return authorId; }
    public void setAuthorId(int authorId) { this.authorId = authorId; }

    public int getChapterNumber() { return chapterNumber; }
    public void setChapterNumber(int chapterNumber) { this.chapterNumber = chapterNumber; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }
}
