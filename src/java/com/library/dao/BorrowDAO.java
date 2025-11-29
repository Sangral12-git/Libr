package com.library.dao;

import com.library.model.Borrow;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BorrowDAO {

    private Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/librarydb",
            "root",
            ""
        );
    }

    // ==========================
    // ISSUE BOOK
    // ==========================
    public boolean issueBook(int userId, int bookId) {
        try {
            Connection con = getConnection();

            // Check quantity
            PreparedStatement stock = con.prepareStatement(
                "SELECT quantity FROM books WHERE id=?"
            );
            stock.setInt(1, bookId);
            ResultSet rs = stock.executeQuery();

            if (rs.next() && rs.getInt("quantity") <= 0) {
                return false;
            }

            // Insert transaction
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO borrow_transactions(user_id, book_id, issued_at, status) " +
                "VALUES (?, ?, NOW(), 'ISSUED')"
            );

            ps.setInt(1, userId);
            ps.setInt(2, bookId);
            ps.executeUpdate();

            // Reduce quantity
            PreparedStatement reduce = con.prepareStatement(
                "UPDATE books SET quantity = quantity - 1, " +
                "available = (quantity - 1 > 0) WHERE id=?"
            );
            reduce.setInt(1, bookId);
            reduce.executeUpdate();

            con.close();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // ==========================
    // RETURN BOOK
    // ==========================
    public void returnBook(int borrowId, int bookId) {
        try {
            Connection con = getConnection();

            PreparedStatement ps = con.prepareStatement(
                "UPDATE borrow_transactions SET returned_at = NOW(), status='RETURNED' " +
                "WHERE id=?"
            );
            ps.setInt(1, borrowId);
            ps.executeUpdate();

            // Increase stock
            PreparedStatement add = con.prepareStatement(
                "UPDATE books SET quantity = quantity + 1, available = TRUE WHERE id=?"
            );
            add.setInt(1, bookId);
            add.executeUpdate();

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ==========================
    // GET FULL BORROW HISTORY (with book details)
    // ==========================
    public List<Borrow> getBorrowHistory(int userId) {

        List<Borrow> list = new ArrayList<>();

        try {
            Connection con = getConnection();

            PreparedStatement ps = con.prepareStatement(
                "SELECT " +
                "bt.id, bt.user_id, bt.book_id, bt.issued_at, bt.returned_at, bt.status, " +
                "b.title AS bookTitle, b.author AS bookAuthor, b.isbn AS bookIsbn " +
                "FROM borrow_transactions bt " +
                "JOIN books b ON bt.book_id = b.id " +
                "WHERE bt.user_id=? " +
                "ORDER BY bt.issued_at DESC"
            );

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Borrow b = new Borrow();

                b.setId(rs.getInt("id"));
                b.setUserId(rs.getInt("user_id"));
                b.setBookId(rs.getInt("book_id"));

                // NEW FIELDS
                b.setBookTitle(rs.getString("bookTitle"));
                b.setBookAuthor(rs.getString("bookAuthor"));
                b.setBookIsbn(rs.getString("bookIsbn"));

                b.setIssueDate(rs.getString("issued_at"));
                b.setReturnDate(rs.getString("returned_at"));
                b.setStatus(rs.getString("status"));

                list.add(b);
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
