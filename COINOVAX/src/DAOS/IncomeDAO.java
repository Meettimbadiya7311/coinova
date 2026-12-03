
package DAOS;

import DAOS.config.DBConnection;
import exception.DatabaseException;
import model.Income;
import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Income Data Access Object (DAO)
 * Handles database operations for Income entity
 */
public class IncomeDAO {
    private Connection connection;

    public IncomeDAO() {
        this.connection = DBConnection.getInstance().getConnection();
    }

    /**
     * Add new income
     * @param income Income object
     * @return Generated income ID
     * @throws DatabaseException If database operation fails
     */
    public int addIncome(Income income) throws DatabaseException {
        String sql = "INSERT INTO incomes (user_id, category_id, amount, description, income_date) " +
                     "VALUES (?, ?, ?, ?, ?)";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setInt(1, income.getUserId());
            pstmt.setInt(2, income.getCategoryId());
            pstmt.setBigDecimal(3, income.getAmount());
            pstmt.setString(4, income.getDescription());
            pstmt.setDate(5, income.getIncomeDate());
            
            pstmt.executeUpdate();
            
            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);
            }
            throw new DatabaseException("Failed to get generated income ID");
        } catch (SQLException e) {
            throw new DatabaseException("Failed to add income: " + e.getMessage(), e);
        }
    }


    //  Get all incomes for a user
     public List<Income> getIncomesByUserId(int userId) throws DatabaseException {
        List<Income> incomes = new ArrayList<>();
        String sql = "SELECT i.*, c.category_name FROM incomes i " +
                "JOIN categories c ON i.category_id = c.category_id " +
                "WHERE i.user_id = ? ORDER BY i.income_date DESC";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, userId);

            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                incomes.add(extractIncomeFromResultSet(rs));
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to get incomes: " + e.getMessage(), e);
        }
        return incomes;
    }

        // Get income by ID
    public Income getIncomeById(int incomeId) throws DatabaseException {
        String sql = "SELECT i.*, c.category_name FROM incomes i " +
                     "JOIN categories c ON i.category_id = c.category_id " +
                     "WHERE i.income_id = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, incomeId);
            
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return extractIncomeFromResultSet(rs);
            }
            return null;
        } catch (SQLException e) {
            throw new DatabaseException("Failed to get income: " + e.getMessage(), e);
        }
    }

     // Delete income

    public void deleteIncome(int incomeId) throws DatabaseException {
        String sql = "DELETE FROM incomes WHERE income_id = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, incomeId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Failed to delete income: " + e.getMessage(), e);
        }
    }

     // Get total income for a user in a specific month/year

    public BigDecimal getTotalIncomeByMonth(int userId, int month, int year) throws DatabaseException {
        String sql = "SELECT COALESCE(SUM(amount), 0) AS total FROM incomes " +
                     "WHERE user_id = ? AND MONTH(income_date) = ? AND YEAR(income_date) = ?";
        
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
            throw new DatabaseException("Failed to get total income: " + e.getMessage(), e);
        }
    }


    //  Get top N incomes by amount for a user


    public List<Income> getTopIncomes(int userId, int limit) throws DatabaseException {
        List<Income> incomes = new ArrayList<>();
        String sql = "SELECT i.*, c.category_name FROM incomes i " +
                     "JOIN categories c ON i.category_id = c.category_id " +
                     "WHERE i.user_id = ? ORDER BY i.amount DESC LIMIT ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, userId);
            pstmt.setInt(2, limit);
            
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                incomes.add(extractIncomeFromResultSet(rs));
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to get top incomes: " + e.getMessage(), e);
        }
        return incomes;
    }

     // Extract Income object from ResultSet

    private Income extractIncomeFromResultSet(ResultSet rs) throws SQLException {
        Income income = new Income();
        income.setIncomeId(rs.getInt("income_id"));
        income.setUserId(rs.getInt("user_id"));
        income.setCategoryId(rs.getInt("category_id"));
        income.setAmount(rs.getBigDecimal("amount"));
        income.setDescription(rs.getString("description"));
        income.setIncomeDate(rs.getDate("income_date"));
        income.setCreatedAt(rs.getTimestamp("created_at"));
        income.setCategoryName(rs.getString("category_name"));
        return income;
    }
}
