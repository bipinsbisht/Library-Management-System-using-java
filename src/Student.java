import java.sql.*;

public class Student extends Login {
    private String studentId;
    private String name;

    public Student(String username, String password, String studentId, String name) {
        super(username, password, "student");
        this.studentId = studentId;
        this.name = name;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String accessBooks() {
        Book book = new Book();
        return book.showBooks();
    }

    public String issueBook(String bookId) {
        Record record = new Record();
        return record.issueBook(bookId, studentId);
    }

    public static void createStudent(String studentId, String name, String username, String password) {
        try (Connection conn = DBConnection.getConnection()) {
            String insertStudent = "INSERT INTO students (id, name) VALUES (?, ?)";
            PreparedStatement ps = conn.prepareStatement(insertStudent);
            ps.setString(1, studentId);
            ps.setString(2, name);
            ps.executeUpdate();

            String insertUser = "INSERT INTO users (username, password, role) VALUES (?, ?, 'student')";
            PreparedStatement ps2 = conn.prepareStatement(insertUser);
            ps2.setString(1, username);
            ps2.setString(2, password);
            ps2.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error creating student: " + e.getMessage());
        }
    }
}
