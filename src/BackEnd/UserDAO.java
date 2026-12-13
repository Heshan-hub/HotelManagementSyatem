/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BackEnd;

import DataBase.DbConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Anuradha
 */
public class UserDAO {

    // Authenticates username and password from MySQL database
    public User login(String username, String password)
            throws InvalidInputException, UnauthorisedAccessException {

        if (username == null || username.trim().isEmpty()) {
            throw new InvalidInputException("Username is required.");
        }
        if (password == null || password.trim().isEmpty()) {
            throw new InvalidInputException("Password is required.");
        }

        String cleanUsername = username.trim();
        String sql = "SELECT user_id, username, password, role, is_active FROM users WHERE LOWER(username) = LOWER(?)";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, cleanUsername);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String dbPassword = rs.getString("password");
                    if (dbPassword.equals(password)) {
                        boolean active = rs.getBoolean("is_active");
                        if (!active) {
                            throw new UnauthorisedAccessException("This user account is inactive.");
                        }
                        return new User(
                                rs.getInt("user_id"),
                                rs.getString("username"),
                                dbPassword,
                                rs.getString("role"),
                                active
                        );
                    }
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Database error during login: " + e.getMessage(), e);
        }

        throw new UnauthorisedAccessException("Invalid username or password.");
    }

    // Checks whether a user's role has permission for a given action/module
    public void checkPermission(User user, String requiredRole)
            throws InvalidInputException, UnauthorisedAccessException {

        if (user == null) {
            throw new UnauthorisedAccessException("User is not logged in.");
        }
        if (requiredRole == null || requiredRole.trim().isEmpty()) {
            throw new InvalidInputException("Required role cannot be empty.");
        }

        String currentRole = user.getRole();
        String targetRole = requiredRole.trim().toUpperCase();

        if ("ADMIN".equalsIgnoreCase(currentRole)) {
            return;
        }

        if (!targetRole.equalsIgnoreCase(currentRole)) {
            throw new UnauthorisedAccessException(
                    "Access denied for role: " + currentRole + " (requires " + targetRole + ")."
            );
        }
    }

    // Registers a new user into MySQL database while preventing duplicate usernames
    public User registerUser(String username, String password, String role)
            throws InvalidInputException, DuplicateRecordException {

        if (username == null || username.trim().isEmpty()) {
            throw new InvalidInputException("Username cannot be empty.");
        }
        if (password == null || password.length() < 4) {
            throw new InvalidInputException("Password must be at least 4 characters long.");
        }
        if (role == null || role.trim().isEmpty()) {
            throw new InvalidInputException("Role cannot be empty.");
        }

        String cleanUsername = username.trim();
        String cleanRole = role.trim().toUpperCase();

        if (findByUsername(cleanUsername) != null) {
            throw new DuplicateRecordException("Username '" + cleanUsername + "' already exists.");
        }

        String sql = "INSERT INTO users (username, password, role, is_active) VALUES (?, ?, ?, ?)";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, cleanUsername);
            ps.setString(2, password);
            ps.setString(3, cleanRole);
            ps.setBoolean(4, true);

            int affectedRows = ps.executeUpdate();
            if (affectedRows == 0) {
                throw new RuntimeException("Creating user failed, no rows affected.");
            }

            try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    int newId = generatedKeys.getInt(1);
                    return new User(newId, cleanUsername, password, cleanRole, true);
                } else {
                    throw new RuntimeException("Creating user failed, no ID obtained.");
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Database error while registering user: " + e.getMessage(), e);
        }
    }

    // Finds a user by username
    public User findByUsername(String username) {
        if (username == null) {
            return null;
        }

        String sql = "SELECT user_id, username, password, role, is_active FROM users WHERE LOWER(username) = LOWER(?)";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username.trim());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new User(
                            rs.getInt("user_id"),
                            rs.getString("username"),
                            rs.getString("password"),
                            rs.getString("role"),
                            rs.getBoolean("is_active")
                    );
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Database error while searching user: " + e.getMessage(), e);
        }
        return null;
    }

    // Returns all users
    public List<User> getAllUsers() {
        List<User> list = new ArrayList<>();
        String sql = "SELECT user_id, username, password, role, is_active FROM users ORDER BY user_id";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new User(
                        rs.getInt("user_id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("role"),
                        rs.getBoolean("is_active")
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Database error while fetching users: " + e.getMessage(), e);
        }
        return list;
    }
}