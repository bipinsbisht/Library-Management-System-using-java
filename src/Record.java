import java.sql.*;

public class Record {
    public String issueBook(String bookId, String studentId) {
        try (Connection conn = DBConnection.getConnection()) {
            String checkSql = "SELECT * FROM records WHERE book_id = ?";
            PreparedStatement ps = conn.prepareStatement(checkSql);
            ps.setString(1, bookId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return "Book " + bookId + " is already issued.";
            }

            String insertSql = "INSERT INTO records (book_id, student_id, issue_date) VALUES (?, ?, CURDATE())";
            PreparedStatement ps2 = conn.prepareStatement(insertSql);
            ps2.setString(1, bookId);
            ps2.setString(2, studentId);
            ps2.executeUpdate();
            return "Book issued successfully to student " + studentId + ".";
        } catch (SQLException e) {
            return "Error issuing book: " + e.getMessage();
        }
    }

    public String returnBook(String bookId) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "DELETE FROM records WHERE book_id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, bookId);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                return "Book returned successfully: " + bookId;
            } else {
                return "Book was not issued: " + bookId;
            }
        } catch (SQLException e) {
            return "Error returning book: " + e.getMessage();
        }
    }

    public String showRecords() {
        StringBuilder sb = new StringBuilder("Issue Records:\n");
        try (Connection conn = DBConnection.getConnection()) {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM records");
            while (rs.next()) {
                sb.append("- Book ID: ").append(rs.getString("book_id"))
                  .append(", Student ID: ").append(rs.getString("student_id"))
                  .append(", Issue Date: ").append(rs.getDate("issue_date")).append("\n");
            }
        } catch (SQLException e) {
            sb.append("Error fetching records: ").append(e.getMessage());
        }
        return sb.toString();
    }
}
