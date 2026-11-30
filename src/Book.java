import java.sql.*;

public class Book {
    public String addBook(String id, String title, String author) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "INSERT INTO books (id, title, author) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, id);
            ps.setString(2, title);
            ps.setString(3, author);
            ps.executeUpdate();
            return "Book added successfully: " + title;
        } catch (SQLException e) {
            return "Error adding book: " + e.getMessage();
        }
    }

    public String removeBook(String id) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "DELETE FROM books WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, id);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                return "Book removed successfully: " + id;
            } else {
                return "Book not found: " + id;
            }
        } catch (SQLException e) {
            return "Error removing book: " + e.getMessage();
        }
    }

    public String showBooks() {
        StringBuilder sb = new StringBuilder("Books in Library:\n");
        try (Connection conn = DBConnection.getConnection()) {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM books");
            while (rs.next()) {
                sb.append("- ID: ").append(rs.getString("id"))
                  .append(", Title: ").append(rs.getString("title"))
                  .append(", Author: ").append(rs.getString("author")).append("\n");
            }
        } catch (SQLException e) {
            sb.append("Error fetching books: ").append(e.getMessage());
        }
        return sb.toString();
    }
}
