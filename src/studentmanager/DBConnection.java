package studentmanager;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * DBConnection.java
 * Manages the JDBC connection to the MySQL database.
 */
public class DBConnection {

    // ─── Change these values to match your MySQL setup ───────────────────────
    private static final String URL      = "jdbc:mysql://localhost:3306/student_db";
    private static final String USER     = "root";       // your MySQL username
    private static final String PASSWORD = "@Priyanshu07"; // your MySQL password
    // ─────────────────────────────────────────────────────────────────────────

    /**
     * Returns a live JDBC Connection to student_db.
     */
    public static Connection getConnection() throws SQLException {
        try {
            // Load the MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found! Add mysql-connector-java to your project.");
            e.printStackTrace();
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
