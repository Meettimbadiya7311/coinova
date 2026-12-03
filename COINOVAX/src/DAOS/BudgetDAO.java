
package DAOS;

import DAOS.config.DBConnection;
import exception.DatabaseException;
import model.Budget;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class BudgetDAO {
    private Connection connection;
    private ExpenseDAO expenseDAO;

    public BudgetDAO() {
        this.connection = DBConnection.getInstance().getConnection();
        this.expenseDAO = new ExpenseDAO();
    }


    public void addBudget(Budget budget) throws DatabaseException {
        String sql = "INSERT INTO budgets (user_id, category_id, budget_amount, month, year) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, budget.getUserId());
            pstmt.setInt(2, budget.getCategoryId());
            pstmt.setBigDecimal(3, budget.getBudgetAmount());
            pstmt.setInt(4, budget.getMonth());
            pstmt.setInt(5, budget.getYear());

            pstmt.executeUpdate();
        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) { // Duplicate entry
                throw new DatabaseException("Budget for this category, month and year already exists!");
            }
            throw new DatabaseException("Failed to add budget: " + e.getMessage(), e);
        }
    }

    /**
     * Get all budgets for a user
     * @param userId User ID
     * @return List of budgets
     * @throws DatabaseException If database operation fails
     */
    public List<Budget> getBudgetsByUserId(int userId) throws DatabaseException {
        List<Budget> budgets = new ArrayList<>();
        String sql = "SELECT b.*, c.category_name FROM budgets b " +
                "JOIN categories c ON b.category_id = c.category_id " +
                "WHERE b.user_id = ? ORDER BY b.year DESC, b.month DESC";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, userId);

            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                Budget budget = extractBudgetFromResultSet(rs);
                // Calculate spent amount
                budget.setSpentAmount(expenseDAO.getTotalExpenseByCategoryAndMonth(
                        userId, budget.getCategoryId(), budget.getMonth(), budget.getYear()
                ));
                budgets.add(budget);
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to get budgets: " + e.getMessage(), e);
        }
        return budgets;
    }

    /**
     * Get budgets for a specific month and year
     * @param userId User ID
     * @param month Month
     * @param year Year
     * @return List of budgets
     * @throws DatabaseException If database operation fails
     */
    public List<Budget> getBudgetsByMonth(int userId, int month, int year) throws DatabaseException {
        List<Budget> budgets = new ArrayList<>();
        String sql = "SELECT b.*, c.category_name FROM budgets b " +
                "JOIN categories c ON b.category_id = c.category_id " +
                "WHERE b.user_id = ? AND b.month = ? AND b.year = ?";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, userId);
            pstmt.setInt(2, month);
            pstmt.setInt(3, year);

            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                Budget budget = extractBudgetFromResultSet(rs);
                // Calculate spent amount
                budget.setSpentAmount(expenseDAO.getTotalExpenseByCategoryAndMonth(
                        userId, budget.getCategoryId(), month, year
                ));
                budgets.add(budget);
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to get budgets: " + e.getMessage(), e);
        }
        return budgets;
    }

    /**
     * Delete budget
     * @param budgetId Budget ID
     * @throws DatabaseException If database operation fails
     */
    public void deleteBudget(int budgetId) throws DatabaseException {
        String sql = "DELETE FROM budgets WHERE budget_id = ?";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, budgetId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Failed to delete budget: " + e.getMessage(), e);
        }
    }

    /**
     * Extract Budget object from ResultSet
     */
    private Budget extractBudgetFromResultSet(ResultSet rs) throws SQLException {
        Budget budget = new Budget();
        budget.setBudgetId(rs.getInt("budget_id"));
        budget.setUserId(rs.getInt("user_id"));
        budget.setCategoryId(rs.getInt("category_id"));
        budget.setBudgetAmount(rs.getBigDecimal("budget_amount"));
        budget.setMonth(rs.getInt("month"));
        budget.setYear(rs.getInt("year"));
        budget.setCreatedAt(rs.getTimestamp("created_at"));
        budget.setCategoryName(rs.getString("category_name"));
        return budget;
    }
}
