import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class Main extends Application {

    private Stage primaryStage;
    private String loggedInRole = "";
    private String loggedInUser = "";

    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;
        DBConnection.initDatabase();
        showLoginScreen();
        primaryStage.setTitle("Library Management System");
        primaryStage.show();
    }

    private void showLoginScreen() {
        VBox root = new VBox(15);
        root.setPadding(new Insets(40));
        root.setAlignment(Pos.CENTER);
        root.setMaxWidth(400);

        Label title = new Label("Library Login");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        TextField userField = new TextField();
        userField.setPromptText("Username");
        PasswordField passField = new PasswordField();
        passField.setPromptText("Password");

        Button loginBtn = new Button("Login");
        loginBtn.setOnAction(e -> {
            String user = userField.getText();
            String pass = passField.getText();
            if (Login.validateLogin(user, pass)) {
                loggedInUser = user;
                loggedInRole = getUserRole(user);
                if ("admin".equals(loggedInRole)) {
                    showAdminScreen();
                } else {
                    showStudentScreen();
                }
            } else {
                showAlert("Login Failed", "Invalid username or password.");
            }
        });

        root.getChildren().addAll(title, userField, passField, loginBtn);
        primaryStage.setScene(new Scene(root, 400, 300));
    }

    private String getUserRole(String username) {
        try (java.sql.Connection conn = DBConnection.getConnection()) {
            java.sql.PreparedStatement ps = conn.prepareStatement(
                    "SELECT role FROM users WHERE username = ?");
            ps.setString(1, username);
            java.sql.ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getString("role");
            }
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
        return "student";
    }

    private void showAdminScreen() {
        VBox root = new VBox(12);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER_LEFT);
        root.setMaxWidth(500);

        Label title = new Label("Admin Panel - Welcome, " + loggedInUser);
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        // Add Book section
        Label addLabel = new Label("Add Book");
        addLabel.setStyle("-fx-font-weight: bold;");
        GridPane addPane = new GridPane();
        addPane.setHgap(10);
        addPane.setVgap(5);
        TextField bidField = new TextField();
        bidField.setPromptText("Book ID");
        TextField titleField = new TextField();
        titleField.setPromptText("Title");
        TextField authorField = new TextField();
        authorField.setPromptText("Author");
        addPane.add(new Label("ID:"), 0, 0);
        addPane.add(bidField, 1, 0);
        addPane.add(new Label("Title:"), 0, 1);
        addPane.add(titleField, 1, 1);
        addPane.add(new Label("Author:"), 0, 2);
        addPane.add(authorField, 1, 2);
        Button addBtn = new Button("Add Book");
        addBtn.setOnAction(e -> {
            Admin admin = new Admin(loggedInUser, "");
            String result = admin.addBook(bidField.getText(), titleField.getText(), authorField.getText());
            outputArea.appendText(result + "\n");
        });
        addPane.add(addBtn, 1, 3);

        // Remove Book section
        Label remLabel = new Label("Remove Book");
        remLabel.setStyle("-fx-font-weight: bold;");
        GridPane remPane = new GridPane();
        remPane.setHgap(10);
        remPane.setVgap(5);
        TextField remBidField = new TextField();
        remBidField.setPromptText("Book ID");
        remPane.add(new Label("ID:"), 0, 0);
        remPane.add(remBidField, 1, 0);
        Button remBtn = new Button("Remove Book");
        remBtn.setOnAction(e -> {
            Admin admin = new Admin(loggedInUser, "");
            String result = admin.removeBook(remBidField.getText());
            outputArea.appendText(result + "\n");
        });
        remPane.add(remBtn, 1, 1);

        // Issue Book section
        Label issueLabel = new Label("Issue Book to Student");
        issueLabel.setStyle("-fx-font-weight: bold;");
        GridPane issuePane = new GridPane();
        issuePane.setHgap(10);
        issuePane.setVgap(5);
        TextField ibidField = new TextField();
        ibidField.setPromptText("Book ID");
        TextField sidField = new TextField();
        sidField.setPromptText("Student ID");
        issuePane.add(new Label("Book ID:"), 0, 0);
        issuePane.add(ibidField, 1, 0);
        issuePane.add(new Label("Student ID:"), 0, 1);
        issuePane.add(sidField, 1, 1);
        Button issueBtn = new Button("Issue Book");
        issueBtn.setOnAction(e -> {
            Admin admin = new Admin(loggedInUser, "");
            String result = admin.issueBook(ibidField.getText(), sidField.getText());
            outputArea.appendText(result + "\n");
        });
        issuePane.add(issueBtn, 1, 2);

        // Show Records
        Button showRecBtn = new Button("Show All Records");
        showRecBtn.setOnAction(e -> {
            Admin admin = new Admin(loggedInUser, "");
            outputArea.appendText(admin.showRecords() + "\n");
        });

        // Show Books
        Button showBookBtn = new Button("Show All Books");
        showBookBtn.setOnAction(e -> {
            Book book = new Book();
            outputArea.appendText(book.showBooks() + "\n");
        });

        // Create Student
        Label csLabel = new Label("Create Student");
        csLabel.setStyle("-fx-font-weight: bold;");
        GridPane csPane = new GridPane();
        csPane.setHgap(10);
        csPane.setVgap(5);
        TextField csId = new TextField();
        csId.setPromptText("Student ID");
        TextField csName = new TextField();
        csName.setPromptText("Name");
        TextField csUser = new TextField();
        csUser.setPromptText("Username");
        TextField csPass = new TextField();
        csPass.setPromptText("Password");
        csPane.add(new Label("ID:"), 0, 0);
        csPane.add(csId, 1, 0);
        csPane.add(new Label("Name:"), 0, 1);
        csPane.add(csName, 1, 1);
        csPane.add(new Label("Username:"), 0, 2);
        csPane.add(csUser, 1, 2);
        csPane.add(new Label("Password:"), 0, 3);
        csPane.add(csPass, 1, 3);
        Button csBtn = new Button("Create Student");
        csBtn.setOnAction(e -> {
            Admin admin = new Admin(loggedInUser, "");
            String result = admin.createStudentId(csId.getText(), csName.getText(),
                    csUser.getText(), csPass.getText());
            outputArea.appendText(result + "\n");
        });
        csPane.add(csBtn, 1, 4);

        outputArea = new TextArea();
        outputArea.setPrefHeight(200);
        outputArea.setEditable(false);

        Button logoutBtn = new Button("Logout");
        logoutBtn.setOnAction(e -> showLoginScreen());

        root.getChildren().addAll(title, addLabel, addPane, remLabel, remPane, issueLabel,
                issuePane, showRecBtn, showBookBtn, csLabel, csPane, outputArea, logoutBtn);

        ScrollPane scroll = new ScrollPane(root);
        primaryStage.setScene(new Scene(scroll, 550, 700));
    }

    private TextArea outputArea;

    private void showStudentScreen() {
        VBox root = new VBox(12);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER_LEFT);
        root.setMaxWidth(500);

        Label title = new Label("Student Panel - Welcome, " + loggedInUser);
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        Button showBooksBtn = new Button("Show Available Books");
        showBooksBtn.setOnAction(e -> {
            Student student = new Student(loggedInUser, "", "", "");
            outputArea.appendText(student.accessBooks() + "\n");
        });

        Label issueLabel = new Label("Issue a Book");
        issueLabel.setStyle("-fx-font-weight: bold;");
        GridPane issuePane = new GridPane();
        issuePane.setHgap(10);
        issuePane.setVgap(5);
        TextField sidField = new TextField();
        sidField.setPromptText("Book ID");
        issuePane.add(new Label("Book ID:"), 0, 0);
        issuePane.add(sidField, 1, 0);
        Button issueBtn = new Button("Issue Book");
        issueBtn.setOnAction(e -> {
            Student student = new Student(loggedInUser, "", "", "");
            String result = student.issueBook(sidField.getText());
            outputArea.appendText(result + "\n");
        });
        issuePane.add(issueBtn, 1, 1);

        outputArea = new TextArea();
        outputArea.setPrefHeight(200);
        outputArea.setEditable(false);

        Button logoutBtn = new Button("Logout");
        logoutBtn.setOnAction(e -> showLoginScreen());

        root.getChildren().addAll(title, showBooksBtn, issueLabel, issuePane, outputArea, logoutBtn);

        ScrollPane scroll = new ScrollPane(root);
        primaryStage.setScene(new Scene(scroll, 500, 500));
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
