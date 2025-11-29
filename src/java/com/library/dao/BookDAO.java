package com.library.dao;

import com.library.model.Book;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {

    private Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/librarydb?useSSL=false",
            "root",
            ""
        );
    }

    // GET ALL BOOKS
    public List<Book> getAllBooks() {
        List<Book> list = new ArrayList<>();

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM books");
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Book b = new Book();
                b.setId(rs.getInt("id"));
                b.setTitle(rs.getString("title"));
                b.setAuthor(rs.getString("author"));
                b.setIsbn(rs.getString("isbn"));
                b.setQuantity(rs.getInt("quantity"));
                b.setAvailable(rs.getBoolean("available"));
                list.add(b);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // ADD BOOK
    public void addBook(Book b) {
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(
                "INSERT INTO books(title, author, isbn, quantity, available) VALUES (?,?,?,?,?)"
             )) {

            ps.setString(1, b.getTitle());
            ps.setString(2, b.getAuthor());
            ps.setString(3, b.getIsbn());
            ps.setInt(4, b.getQuantity());
            ps.setBoolean(5, b.getQuantity() > 0);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // GET BOOK BY ID
    public Book getBook(int id) {
        Book b = null;

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM books WHERE id=?")) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                b = new Book();
                b.setId(rs.getInt("id"));
                b.setTitle(rs.getString("title"));
                b.setAuthor(rs.getString("author"));
                b.setIsbn(rs.getString("isbn"));
                b.setQuantity(rs.getInt("quantity"));
                b.setAvailable(rs.getBoolean("available"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return b;
    }

    // UPDATE BOOK
    public void updateBook(Book b) {
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(
                "UPDATE books SET title=?, author=?, isbn=?, quantity=?, available=? WHERE id=?"
             )) {

            ps.setString(1, b.getTitle());
            ps.setString(2, b.getAuthor());
            ps.setString(3, b.getIsbn());
            ps.setInt(4, b.getQuantity());
            ps.setBoolean(5, b.getQuantity() > 0);
            ps.setInt(6, b.getId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE BOOK
    public void deleteBook(int id) {
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement("DELETE FROM books WHERE id=?")) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // REDUCE QUANTITY WHEN ISSUED
    public void reduceQuantity(int bookId) {
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(
                "UPDATE books " +
                "SET quantity = quantity - 1, " +
                "    available = CASE WHEN quantity - 1 > 0 THEN TRUE ELSE FALSE END " +
                "WHERE id=?"
             )) {

            ps.setInt(1, bookId);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // INCREASE QUANTITY WHEN RETURNED
    public void increaseQuantity(int bookId) {
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(
                "UPDATE books SET quantity = quantity + 1, available = TRUE WHERE id=?"
             )) {

            ps.setInt(1, bookId);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
