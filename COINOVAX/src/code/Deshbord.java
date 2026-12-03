package code;

import exception.DatabaseException;
import model.Expense;

import java.math.BigDecimal;
import java.util.Calendar;
import java.util.List;

public class Deshbord {

    private
     void clear(){
        for(int i=0;i<30;i++) System.out.println();
    }
    void showDashboard() {
        clear();
        Calendar cal = Calendar.getInstance();
        int currentMonth = cal.get(Calendar.MONTH) + 1;
        int currentYear = cal.get(Calendar.YEAR);
        String currentDateStr = dateFormat.format(cal.getTime());

        try {
            // Calculate financial data
            BigDecimal totalIncome = incomeDAO.getTotalIncomeByMonth(currentUser.getUserId(), currentMonth, currentYear);
            BigDecimal totalExpense = expenseDAO.getTotalExpenseByMonth(currentUser.getUserId(), currentMonth, currentYear);
            BigDecimal balance = totalIncome.subtract(totalExpense);

            // Get Top 2 items
            List<Income> topIncomes = incomeDAO.getTopIncomes(currentUser.getUserId(), 2);
            List<Expense> topExpenses = expenseDAO.getTopExpenses(currentUser.getUserId(), 2);
            List<Investment> topInvestments = investmentDAO.getTopInvestments(currentUser.getUserId(), 2);

            // Display header
            System.out.println("╔══════════════════════════════════════════════════════╗");
            System.out.println("║              coinovaa               ║");
            System.out.println("╠══════════════════════════════════════════════════════╣");
            System.out.printf("║  User : %-40s║%n", currentUser.getFullName());
            System.out.printf("║  Date : %-40s║%n", currentDateStr);
            System.out.printf("║  Balance : %-38s║%n", currencyFormat.format(balance));
            System.out.println("╚══════════════════════════════════════════════════════╝");

            // Display summary
            System.out.println("\n           ========================================================");
            System.out.println("                              DASHBOARD                          ");
            System.out.println("           ========================================================");
            System.out.println();
            System.out.printf("           Income        : %-20s%n", currencyFormat.format(totalIncome));
            System.out.printf("           Expense       : %-20s%n", currencyFormat.format(totalExpense));
            System.out.printf("           Savings       : %-20s%n", currencyFormat.format(balance));
            System.out.println();

            // Budget used (simplified)
            int budgetPercent = totalIncome.compareTo(BigDecimal.ZERO) > 0
                    ? Math.min(100, (totalExpense.multiply(BigDecimal.valueOf(100)).divide(totalIncome, 0, BigDecimal.ROUND_HALF_UP)).intValue())
                    : 0;
            System.out.println("           Budget Used   : " + getProgressBar(budgetPercent, 20) + " " + budgetPercent + "%");
            System.out.println();

            // Show Top 2 Incomes
            System.out.println("            Top 2 Incomes");
            System.out.println("           --------------------------------------------------------");
            if (topIncomes.isEmpty()) {
                System.out.println("           No incomes yet!");
            } else {
                for (Income inc : topIncomes) {
                    System.out.printf("           ✔ %-20s +%-15s%n", inc.getCategoryName(), currencyFormat.format(inc.getAmount()));
                }
            }
            System.out.println("           --------------------------------------------------------");
            System.out.println();

            // Show Top 2 Expenses
            System.out.println("            Top 2 Expenses");
            System.out.println("           --------------------------------------------------------");
            if (topExpenses.isEmpty()) {
                System.out.println("           No expenses yet!");
            } else {
                for (Expense exp : topExpenses) {
                    System.out.printf("           ✔ %-20s -%-15s%n", exp.getCategoryName(), currencyFormat.format(exp.getAmount()));
                }
            }
            System.out.println("           --------------------------------------------------------");
            System.out.println();

            // Show Top 2 Investments
            System.out.println("            Top 2 Investments");
            System.out.println("           --------------------------------------------------------");
            if (topInvestments.isEmpty()) {
                System.out.println("           No investments yet!");
            } else {
                for (Investment inv : topInvestments) {
                    System.out.printf("           ✔ %-20s %-15s%n", inv.getInvestmentName(), currencyFormat.format(inv.getCurrentValue()));
                }
            }
            System.out.println("           --------------------------------------------------------");
            System.out.println();

            // Menu options
            System.out.println("┌──────────────── Dashboard ────────────────┐");
            System.out.println("│ [1] 💰 Income                             │");
            System.out.println("│ [2] 💸 Expenses                           │");
            System.out.println("│ [3] 📊 Budget                             │");
            System.out.println("│ [4] 💳 Loans                              │");
            System.out.println("│ [5] 📊 SIP (Systematic Investment)       │");
            System.out.println("│ [6] 📈 Investments                        │");
            System.out.println("│ [7] 📑 Reports                            │");
            System.out.println("│ [8] 📉 Analytics                          │");
            System.out.println("│ [9] 📝 Categories                          │");
            System.out.println("│ [10] ⚙ Profile                            │");
            System.out.println("│ [11] 🚪 Logout                            │");
            System.out.println("└───────────────────────────────────────────┘");
            System.out.print("\n➜ Select Option: ");

            int choice = getIntInput();
            switch (choice) {
                case 1:
                    manageIncome();
                    break;
                case 2:
                    manageExpenses();
                    break;
                case 3:
                    manageBudgets();
                    break;
                case 4:
                    manageLoans();
                    break;
                case 5:
                    manageSips();
                    break;
                case 6:
                    manageInvestments();
                    break;
                case 7:
                    showReportsMenu();
                    break;
                case 8:
                    try {
                        analyticsService.displayAnalyticsSummary(currentUser.getUserId(), currentMonth, currentYear);
                    } catch (DatabaseException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    pause();
                    break;
                case 9:
                    manageCategories();
                    break;
                case 10:
                    showProfile();
                    break;
                case 11:
                    currentUser = null;
                    System.out.println("\n✅ Logged out successfully!");
                    pause();
                    break;
                default:
                    System.out.println("\n❌ Invalid choice! Please try again.");
                    pause();
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            pause();
        }
    }


}
