package com.library.dao;

import com.library.model.User;
import java.sql.*;

public class UserDAO {

    private Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/librarydb",
                "root",
                ""
        );
    }

    // REGISTER USER
    public boolean register(User u) {
        try {
            Connection con = getConnection();

            // check username
            PreparedStatement chk = con.prepareStatement("SELECT * FROM users WHERE username=?");
            chk.setString(1, u.getUsername());
            ResultSet rs = chk.executeQuery();

            if (rs.next()) {
                return false; // username taken
            }

            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO users(full_name,email,username,password,role) VALUES (?,?,?,?,?)"
            );

            ps.setString(1, u.getFullName());
            ps.setString(2, u.getEmail());
            ps.setString(3, u.getUsername());
            ps.setString(4, u.getPassword());
            ps.setString(5, u.getRole());

            ps.executeUpdate();
            con.close();

            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // LOGIN USER
    public User login(String username, String password) {
        try {
            Connection con = getConnection();

            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM users WHERE username=? AND password=?"
            );

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                User u = new User();
                u.setId(rs.getInt("id"));
                u.setFullName(rs.getString("full_name"));
                u.setEmail(rs.getString("email"));
                u.setUsername(rs.getString("username"));
                u.setPassword(rs.getString("password"));
                u.setRole(rs.getString("role"));

                return u;
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}
