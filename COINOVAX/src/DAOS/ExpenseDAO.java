
package DAOS;

import DAOS.config.DBConnection;
import exception.DatabaseException;
import model.Expense;
import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Expense Data Access Object (DAO)
 * Handles database operations for Expense entity
 */
public class ExpenseDAO {
    private Connection connection;

    public ExpenseDAO() {
        this.connection = DBConnection.getInstance().getConnection();
    }

    /**
     * Add new expense
     * @param expense Expense object
     * @return Generated expense ID
     * @throws DatabaseException If database operation fails
     */
    public int addExpense(Expense expense) throws DatabaseException {
        String sql = "INSERT INTO expenses (user_id, category_id, amount, description, expense_date) " +
                     "VALUES (?, ?, ?, ?, ?)";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setInt(1, expense.getUserId());
            pstmt.setInt(2, expense.getCategoryId());
            pstmt.setBigDecimal(3, expense.getAmount());
            pstmt.setString(4, expense.getDescription());
            pstmt.setDate(5, expense.getExpenseDate());
            
            pstmt.executeUpdate();
            
            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);
            }
            throw new DatabaseException("Failed to get generated expense ID");
        } catch (SQLException e) {
            throw new DatabaseException("Failed to add expense: " + e.getMessage(), e);
        }
    }

    /**
     * Get all expenses for a user
     * @param userId User ID
     * @return List of expenses
     * @throws DatabaseException If database operation fails
     */
    public List<Expense> getExpensesByUserId(int userId) throws DatabaseException {
        List<Expense> expenses = new ArrayList<>();
        String sql = "SELECT e.*, c.category_name FROM expenses e " +
                     "JOIN categories c ON e.category_id = c.category_id " +
                     "WHERE e.user_id = ? ORDER BY e.expense_date DESC";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, userId);
            
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                expenses.add(extractExpenseFromResultSet(rs));
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to get expenses: " + e.getMessage(), e);
        }
        return expenses;
    }

    /**
     * Get expense by ID
     * @param expenseId Expense ID
     * @return Expense object
     * @throws DatabaseException If database operation fails
     */
    public Expense getExpenseById(int expenseId) throws DatabaseException {
        String sql = "SELECT e.*, c.category_name FROM expenses e " +
                     "JOIN categories c ON e.category_id = c.category_id " +
                     "WHERE e.expense_id = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, expenseId);
            
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return extractExpenseFromResultSet(rs);
            }
            return null;
        } catch (SQLException e) {
            throw new DatabaseException("Failed to get expense: " + e.getMessage(), e);
        }
    }

    /**
     * Delete expense
     * @param expenseId Expense ID
     * @throws DatabaseException If database operation fails
     */
    public void deleteExpense(int expenseId) throws DatabaseException {
        String sql = "DELETE FROM expenses WHERE expense_id = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, expenseId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Failed to delete expense: " + e.getMessage(), e);
        }
    }

    /**
     * Get total expense for a user in a specific month/year and category
     * @param userId User ID
     * @param categoryId Category ID
     * @param month Month
     * @param year Year
     * @return Total expense amount
     * @throws DatabaseException If database operation fails
     */
    public BigDecimal getTotalExpenseByCategoryAndMonth(int userId, int categoryId, int month, int year) throws DatabaseException {
        String sql = "SELECT COALESCE(SUM(amount), 0) AS total FROM expenses " +
                     "WHERE user_id = ? AND category_id = ? AND MONTH(expense_date) = ? AND YEAR(expense_date) = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, userId);
            pstmt.setInt(2, categoryId);
            pstmt.setInt(3, month);
            pstmt.setInt(4, year);
            
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getBigDecimal("total");
            }
            return BigDecimal.ZERO;
        } catch (SQLException e) {
            throw new DatabaseException("Failed to get total expense: " + e.getMessage(), e);
        }
    }

    /**
     * Get total expense for a user in a specific month/year
     * @param userId User ID
     * @param month Month
     * @param year Year
     * @return Total expense amount
     * @throws DatabaseException If database operation fails
     */
    public BigDecimal getTotalExpenseByMonth(int userId, int month, int year) throws DatabaseException {
        String sql = "SELECT COALESCE(SUM(amount), 0) AS total FROM expenses " +
                     "WHERE user_id = ? AND MONTH(expense_date) = ? AND YEAR(expense_date) = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, userId);
            pstmt.setInt(2, month);
            pstmt.setInt(3, year);
            
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getBigDecimal("total");
            }
            return BigDecimal.ZERO;
        } catch (SQLException e) {
            throw new DatabaseException("Failed to get total expense: " + e.getMessage(), e);
        }
    }

    /**
     * Get top N expenses by amount for a user
     * @param userId User ID
     * @param limit Number of top expenses to get
     * @return List of top expenses
     * @throws DatabaseException If database operation fails
     */
    public List<Expense> getTopExpenses(int userId, int limit) throws DatabaseException {
        List<Expense> expenses = new ArrayList<>();
        String sql = "SELECT e.*, c.category_name FROM expenses e " +
                     "JOIN categories c ON e.category_id = c.category_id " +
                     "WHERE e.user_id = ? ORDER BY e.amount DESC LIMIT ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, userId);
            pstmt.setInt(2, limit);
            
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                expenses.add(extractExpenseFromResultSet(rs));
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to get top expenses: " + e.getMessage(), e);
        }
        return expenses;
    }

    /**
     * Extract Expense object from ResultSet
     */
    private Expense extractExpenseFromResultSet(ResultSet rs) throws SQLException {
        Expense expense = new Expense();
        expense.setExpenseId(rs.getInt("expense_id"));
        expense.setUserId(rs.getInt("user_id"));
        expense.setCategoryId(rs.getInt("category_id"));
        expense.setAmount(rs.getBigDecimal("amount"));
        expense.setDescription(rs.getString("description"));
        expense.setExpenseDate(rs.getDate("expense_date"));
        expense.setCreatedAt(rs.getTimestamp("created_at"));
        expense.setCategoryName(rs.getString("category_name"));
        return expense;
    }
}
