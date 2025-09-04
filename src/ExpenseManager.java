import java.sql.*;
import java.util.Scanner;

public class ExpenseManager {

    // Insert Expense
    public void addExpense(Expense expense) {
        String sql = "INSERT INTO expenses (category, description, amount, date) VALUES (?, ?, ?, ?)";
        try (Connection conn = Database.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, expense.getCategory());
            stmt.setString(2, expense.getDescription());
            stmt.setDouble(3, expense.getAmount());
            stmt.setString(4, expense.getDate());
            stmt.executeUpdate();
            System.out.println("✅ Expense Added Successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Generate Monthly Report
    public void monthlyReport() {
        String sql = "SELECT category, SUM(amount) as total FROM expenses " +
                "WHERE MONTH(date) = MONTH(CURRENT_DATE()) " +
                "AND YEAR(date) = YEAR(CURRENT_DATE()) " +
                "GROUP BY category";
        try (Connection conn = Database.getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            System.out.println("\n📊 Monthly Expense Report:");
            while (rs.next()) {
                System.out.println(rs.getString("category") + " : " + rs.getDouble("total"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
