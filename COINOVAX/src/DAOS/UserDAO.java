package DAOS;
import DAOS.config.DBConnection;
import exception.DatabaseException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.User;

/**
 * User Data Access Object (DAO)
 * Handles database operations for User entity
 */
public class UserDAO {
    private Connection connection;

    public UserDAO() {
        this.connection = DBConnection.getInstance().getConnection();
    }

    /**
     * Register a new user
     * @param user User object to register
     * @throws DatabaseException If database operation fails
     */
    public void registerUser(User user) throws DatabaseException {
        String sql = "INSERT INTO users (username, password, email, full_name, security_question, security_answer, role) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, user.getUsername());
            pstmt.setString(2, user.getPassword());
            pstmt.setString(3, user.getEmail());
            pstmt.setString(4, user.getFullName());
            pstmt.setString(5, user.getSecurityQuestion());
            pstmt.setString(6, user.getSecurityAnswer());
            pstmt.setString(7, user.getRole());

            pstmt.executeUpdate();
        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) { // Duplicate entry
                throw new DatabaseException("Username or email already exists!");
            }
            throw new DatabaseException("Failed to register user: " + e.getMessage(), e);
        }
    }

    /**
     * Login user
     * @param username Username
     * @param password Password
     * @return User object if login successful, null otherwise
     * @throws DatabaseException If database operation fails
     */
    public User loginUser(String username, String password) throws DatabaseException {
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, username);
            pstmt.setString(2, password);

            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return extractUserFromResultSet(rs);
            }
            return null;
        } catch (SQLException e) {
            throw new DatabaseException("Login failed: " + e.getMessage(), e);
        }
    }

    /**
     * Get user by ID
     * @param userId User ID
     * @return User object
     * @throws DatabaseException If database operation fails
     */
    public User getUserById(int userId) throws DatabaseException {
        String sql = "SELECT * FROM users WHERE user_id = ?";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, userId);

            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return extractUserFromResultSet(rs);
            }
            return null;
        } catch (SQLException e) {
            throw new DatabaseException("Failed to get user: " + e.getMessage(), e);
        }
    }

    /**
     * Get user by username
     * @param username Username
     * @return User object
     * @throws DatabaseException If database operation fails
     */
    public User getUserByUsername(String username) throws DatabaseException {
        String sql = "SELECT * FROM users WHERE username = ?";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, username);

            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return extractUserFromResultSet(rs);
            }
            return null;
        } catch (SQLException e) {
            throw new DatabaseException("Failed to get user: " + e.getMessage(), e);
        }
    }

    /**
     * Get all users (admin only)
     * @return List of all users
     * @throws DatabaseException If database operation fails
     */
    public List<User> getAllUsers() throws DatabaseException {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM users ORDER BY created_at DESC";

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                users.add(extractUserFromResultSet(rs));
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to get users: " + e.getMessage(), e);
        }
        return users;
    }

    /**
     * Reset password
     * @param username Username
     * @param securityAnswer Security answer
     * @param newPassword New password
     * @return true if password reset successful
     * @throws DatabaseException If database operation fails
     */
    public boolean resetPassword(String username, String securityAnswer, String newPassword) throws DatabaseException {
        String sql = "UPDATE users SET password = ? WHERE username = ? AND security_answer = ?";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, newPassword);
            pstmt.setString(2, username);
            pstmt.setString(3, securityAnswer);

            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            throw new DatabaseException("Failed to reset password: " + e.getMessage(), e);
        }
    }

    /**
     * Extract User object from ResultSet
     */
    private User extractUserFromResultSet(ResultSet rs) throws SQLException {
        User user = new User();
        user.setUserId(rs.getInt("user_id"));
        user.setUsername(rs.getString("username"));
        user.setPassword(rs.getString("password"));
        user.setEmail(rs.getString("email"));
        user.setFullName(rs.getString("full_name"));
        user.setSecurityQuestion(rs.getString("security_question"));
        user.setSecurityAnswer(rs.getString("security_answer"));
        user.setRole(rs.getString("role"));
        user.setCreatedAt(rs.getTimestamp("created_at"));
        return user;
    }
}
