//import java.sql.*;

public class Admin extends Login {
    public Admin(String username, String password) {
        super(username, password, "admin");
    }

    public String addBook(String id, String title, String author) {
        Book book = new Book();
        return book.addBook(id, title, author);
    }

    public String removeBook(String id) {
        Book book = new Book();
        return book.removeBook(id);
    }

    public String issueBook(String bookId, String studentId) {
        Record record = new Record();
        return record.issueBook(bookId, studentId);
    }

    public String showRecords() {
        Record record = new Record();
        return record.showRecords();
    }

    public String createStudentId(String studentId, String name, String username, String password) {
        Student.createStudent(studentId, name, username, password);
        return "Student created: " + name;
    }
}
