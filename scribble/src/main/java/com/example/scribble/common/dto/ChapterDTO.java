package com.example.scribble.common.dto;

import java.io.Serializable;

public class ChapterDTO implements Serializable {
    private static final long serialVersionUID = 1L;
    private int chapterId;
    private int bookId;
    private int authorId;
    private int chapterNumber;
    public ChapterDTO() {}
    public int getChapterId() { return chapterId; }
    public void setChapterId(int chapterId) { this.chapterId = chapterId; }
    public int getBookId() { return bookId; }
    public void setBookId(int bookId) { this.bookId = bookId; }
    public int getAuthorId() { return authorId; }
    public void setAuthorId(int authorId) { this.authorId = authorId; }
    public int getChapterNumber() { return chapterNumber; }
    public void setChapterNumber(int chapterNumber) { this.chapterNumber = chapterNumber; }
}