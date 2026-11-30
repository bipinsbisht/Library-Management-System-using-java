import java.sql.*;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/library_db";
    private static final String USER = "root";
    private static final String PASS = "741230";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    public static void initDatabase() {
        try (Connection conn = getConnection()) {
            Statement stmt = conn.createStatement();
            stmt.execute("CREATE DATABASE IF NOT EXISTS library_db");
            conn.setCatalog("library_db");
            stmt.execute("CREATE TABLE IF NOT EXISTS books (" +
                    "id VARCHAR(20) PRIMARY KEY, " +
                    "title VARCHAR(100), " +
                    "author VARCHAR(100))");
            stmt.execute("CREATE TABLE IF NOT EXISTS students (" +
                    "id VARCHAR(20) PRIMARY KEY, " +
                    "name VARCHAR(100))");
            stmt.execute("CREATE TABLE IF NOT EXISTS records (" +
                    "book_id VARCHAR(20), " +
                    "student_id VARCHAR(20), " +
                    "issue_date DATE)");
            stmt.execute("CREATE TABLE IF NOT EXISTS users (" +
                    "username VARCHAR(50) PRIMARY KEY, " +
                    "password VARCHAR(50), " +
                    "role VARCHAR(20))");
        } catch (SQLException e) {
            System.out.println("Database init error: " + e.getMessage());
        }
    }
}
