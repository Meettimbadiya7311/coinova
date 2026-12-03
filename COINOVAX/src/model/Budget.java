
package model;

import java.math.*;
import java.sql.Timestamp;

public class Budget {
    private int budgetId;
    private int userId;
    private int categoryId;
    private BigDecimal budgetAmount;
    private int month;
    private int year;
    private String categoryName;
    private BigDecimal spentAmount;

    // Default constructor
    public Budget() {
    }

    // Parameterized constructor
    public Budget(int userId, int categoryId, BigDecimal budgetAmount, int month, int year) {
        this.userId = userId;
        this.categoryId = categoryId;
        this.budgetAmount = budgetAmount;
        this.month = month;
        this.year = year;
    }

    // Getters and Setters
    public int getBudgetId() {
        return budgetId;
    }

    public void setBudgetId(int budgetId) {
        this.budgetId = budgetId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public BigDecimal getBudgetAmount() {
        return budgetAmount;
    }

    public void setBudgetAmount(BigDecimal budgetAmount) {
        this.budgetAmount = budgetAmount;
    }

    public int getMonth() {
        return month;
    }

    public void setMonth(int month) {
        this.month = month;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public BigDecimal getSpentAmount() {
        return spentAmount;
    }

    public void setSpentAmount(BigDecimal spentAmount) {
        this.spentAmount = spentAmount;
    }

    @Override
    public String toString() {
        return "Budget{" +
                "budgetId=" + budgetId +
                ", userId=" + userId +
                ", categoryId=" + categoryId +
                ", budgetAmount=" + budgetAmount +
                ", month=" + month +
                ", year=" + year +
                ", categoryName='" + categoryName + '\'' +
                ", spentAmount=" + spentAmount +
                '}';
    }
}
