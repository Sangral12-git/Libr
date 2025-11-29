package com.library.model;

import java.io.Serializable;

public class Borrow implements Serializable {

    private int id;
    private int userId;
    private int bookId;

    private String bookTitle;      // NEW
    private String bookAuthor;     // NEW
    private String bookIsbn;       // NEW

    private String issueDate;
    private String returnDate;
    private String status;

    // --- ID ---
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    // --- USER ID ---
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    // --- BOOK ID ---
    public int getBookId() { return bookId; }
    public void setBookId(int bookId) { this.bookId = bookId; }

    // --- BOOK TITLE ---
    public String getBookTitle() { return bookTitle; }
    public void setBookTitle(String bookTitle) { this.bookTitle = bookTitle; }

    // --- BOOK AUTHOR ---
    public String getBookAuthor() { return bookAuthor; }
    public void setBookAuthor(String bookAuthor) { this.bookAuthor = bookAuthor; }

    // --- BOOK ISBN ---
    public String getBookIsbn() { return bookIsbn; }
    public void setBookIsbn(String bookIsbn) { this.bookIsbn = bookIsbn; }

    // --- ISSUE DATE ---
    public String getIssueDate() { return issueDate; }
    public void setIssueDate(String issueDate) { this.issueDate = issueDate; }

    // --- RETURN DATE ---
    public String getReturnDate() { return returnDate; }
    public void setReturnDate(String returnDate) { this.returnDate = returnDate; }

    // --- STATUS ---
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
