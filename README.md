# Library-Management-System-using-java

A Java application that demonstrates core Object‑Oriented Programming (OOP) concepts using JavaFX for the user interface and MySQL as the backend database.

📖 Overview

This project implements a simple library system with the following core capabilities:

Feature	Description
Authentication	Users (admin or student) log in with username/password.
Book Management	Add, remove, and view books stored in MySQL.
Book Issuance	Students can issue books; admin can issue books to students.
Record Management	Tracks which book is issued to which student and when.
Student Management	Admin can create student accounts.
JavaFX UI	Separate login screen, admin panel, and student panel.
MySQL Database	Stores users, books, students, and records.

The project demonstrates core OOP concepts: inheritance, encapsulation, abstraction, polymorphism, and association.

📋 Prerequisites
Requirement	Details
Java Development Kit	JDK 11 or newer (must be on your PATH).
MySQL Server	Version 5.7+ (or MariaDB). Create a database named library_db.
MySQL Connector/J	mysql-connector-j-26.10.0.jar (or newer).
JavaFX SDK	Version 27.0.1.1 (or newer). Download from https://gluonhq.com/products/javafx/ and unzip.
JavaFX SDK JARs	Place the following JARs in the project’s lib folder:
javafx-controls.jar
javafx-graphics.jar
javafx-base.jar (and any other required JARs).
MySQL JDBC Driver	mysql-connector-j-26.10.0.jar (or newer).
JavaFX SDK Path	Note the absolute path to the lib folder (e.g., C:\codefiles\projects\proj2_library_management_system\javafx-sdk-27.0.1.1\lib).
MySQL Credentials	Update DBConnection.java with your MySQL URL, username, and password.


Directory Layout (after setup)
proj2_library_management_system/
│
├─ src/                     # Source files (move all .java files here)
│   ├── Admin.java
│   ├── Book.java
│   ├── DBConnection.java
│   ├── Login.java
│   ├── Main.java
│   └── Record.java
│   └── Student.java
│
├─ bin/                    # Compiled .class files (created by javac)
│
├─ lib/                  # Libraries
│   └─ mysql-connector-j-26.10.0.jar
│   └─ javafx-sdk-27.0.1.1/
│       └─ lib/          # all JavaFX JAR files (e.g., javafx-controls.jar)
│
└─ src.zip               # (optional) original zip file


Directory Layout (after moving files)

proj2_library_management_system/
│
├─ src/                     # Source files (move all .java files here)
│   ├── Admin.java
│   ├── Book.java
│   ├── DBConnection.java
│   ├── Login.java
│   ├── Main.java
│   └── Record.java
│   └── Student.java
│
├─ bin/                    # Compiled .class files (created by javac)
│
├─ lib/                    # Libraries
│   └─ mysql-connector-j-26.10.0.jar
│   └─ javafx-sdk-27.0.1.1/
│       └─ lib/          # all JavaFX JAR files (e.g., javafx-controls.jar)
│
└─ src.zip                 # (optional) original zip file



📋 Setup Instructions
1. Install & Verify Java
bash java -version
# Should show version 11 or newer

If not installed, download and install JDK 11+ from Oracle or Adoptium.

2. Install MySQL
Install MySQL Server (or MariaDB).
Create a database:
sql
CREATE DATABASE library_db;
USE library_db;
Create the required tables (run once):
sql
CREATE TABLE users (
    username VARCHAR(50) PRIMARY KEY,
    password VARCHAR(50),
    role VARCHAR(20)
);

INSERT INTO users (username, password, role) VALUES ('admin', 'admin123', 'admin');

CREATE TABLE books (
    id VARCHAR(20) PRIMARY KEY,
    title VARCHAR(100),
    author VARCHAR(100)
);

CREATE TABLE students (
    id VARCHAR(20) PRIMARY KEY,
    name VARCHAR(100)
);

CREATE TABLE records (
    book_id VARCHAR(20),
    student_id VARCHAR(20),
    issue_date DATE
);
4. Prepare the JavaFX SDK
Download the JavaFX SDK (e.g., javafx-sdk-27.0.1.1) from https://gluonhq.com/products/javafx/.
Extract it to a folder of your choice, e.g., C:\codefiles\projects\proj2_library_management_system\javafx-sdk-27.0.1.1.
Verify that the lib folder inside the SDK contains the required JAR files (javafx-controls.jar, javafx-graphics.jar, etc.).

4. Prepare the Project Structure
Create a folder named src in the project root.
Move all .java source files (Admin.java, Book.java, DBConnection.java, Login.java, Main.java, Record.java, Student.java) into the src folder.
Create a folder named bin (this will hold compiled .class files).
Place the MySQL JDBC driver JAR (mysql-connector-j-26.10.0.jar) and all JavaFX JAR files (javafx-sdk-27.0.1.1/lib/*.jar) in a folder called lib at the project root (or any location you prefer, just adjust the commands below).
4.4. Compile the Project

Open a terminal (Command Prompt, PowerShell, or any shell) and run from the project root (proj2_library_management_system):

cmd
javac -d bin -cp "mysql-connector-j-26.10.0.jar;C:\codefiles\projects\proj2_library_management_system\javafx-sdk-27.0.1.1\lib\*" src\*.java

Explanation:

-d bin → put compiled .class files in the bin folder.
src\*.java → compile every .java file in the src folder.
-cp "mysql-connector-j-26.10.0.jar;C:\codefiles\projects\proj2_library_management_system\javafx-sdk-27.0.1.1\lib\*" tells the compiler where to find the required libraries.

If the compilation succeeds, you will see no output and new .class files will appear in the bin folder.

4.4. Run the Application
cmd
java --module-path "C:\codefiles\projects\proj2_library_management_system\javafx-sdk-27.0.1.1\lib" ^
     --add-modules javafx.controls,javafx.graphics ^
     -cp "bin;mysql-connector-j-26.10.0.jar" Main

Explanation

--module-path points to the JavaFX SDK lib folder.
--add-modules javafx.controls,javafx.graphics enables the JavaFX UI modules.
-cp "bin;mysql-connector-j-26.10.0.jar" adds the compiled classes and MySQL driver to the classpath.
Main is the entry point (Main.java).

If everything is set up correctly, a JavaFX window titled “Library Management System” will appear.

4.4.1. Optional: One‑Click Run via launch.json (VS Code)
Open the .vscode folder (create it if missing).
Add a file named launch.json with the following content (adjust the JavaFX path if needed):
jsonc
{
    "version": "0.2.0",
    "configurations": [
        {
            "type": "java",
            "name": "Library Management System",
            "request": "launch",
            "mainClass": "Main",
            "cwd": "${workspaceFolder}",
            "vmArgs": "--module-path \"C:\\codefiles\\projects\\proj2_library_management_system\\javafx-sdk-27.0.1.1\\lib\" --add-modules javafx.controls,javafx.graphics --enable-native-access=ALL-UNNAMED -cp \"bin;mysql-connector-j-26.10.0.jar\""
        }
    }
}

Now you can press F5 (or click the green ▶️ button) in VS Code to run the application.

4.5. Clean Build (Optional)

If you encounter stale class files, delete the bin folder and re‑run the compile command.

4.5. Clean Up (Optional)

To delete all generated class files:

bash
rmdir /s /q bin
📂 Project Structure Overview
proj2_library_management_system/
│
├─ src/                     # Source files (move all .java files here)
│   ├── Admin.java
│   ├── Book.java
│   ├── DBConnection.java
│   ├── Login.java
│   ├── Main.java
│   └── Record.java
│   └── Student.java
│
├─ bin/                    # Compiled .class files (created by javac)
│
├─ lib/                    # Libraries
│   └─ mysql-connector-j-26.10.0.jar
│   └─ javafx-sdk-27.0.1.1/
│       └─ lib/          # all JavaFX JAR files (e.g., javafx-controls.jar)
│
└─ src.zip                 # (optional) original zip file
Key Classes & Their Responsibilities
Class	Responsibility
Login	Handles username/password validation; interacts with DBConnection to query the users table.
Student	Extends Login. Provides methods to view books and issue books using their studentId.
Admin	Extends Login. Provides admin‑only operations (add/remove books, issue books to students, view records, create student accounts).
Book	Manages the books table (add, remove, list).
Record	Manages the records table (issue, return, view records).
DBConnection	Centralized JDBC helper; creates the database and tables on first run.
Main	JavaFX entry point; creates UI screens (login, admin panel, student panel) and routes based on user role.
Use Case Diagram

The Use Case Diagram (use_case_diagram.png) shows two actors:

Admin – can Login, Add Book, Remove Book, Issue Book, Return Book, Create Student Account, View Issue Records.
Student – can Login, View / Search Books, Issue Book, Return Book, View My Issued Books.

Both actors interact with the same system boundary (the Library Management System).

Use Case Diagram

The Use Case Diagram (use_case_diagram.png) shows two actors:

Admin – can Login, Add Book, Remove Book, Issue Book, Return Book, Create Student Account, View Issue Records.
Student – can Login, View / Search Books, Issue Book, Return Book, View My Issued Books.

Both actors interact with the same system boundary (the Library Management System).

Use Case Diagram

The Use Case Diagram (use_case_diagram.png) shows two actors:

Admin – can Login, Add Book, Remove Book, Issue Book, Return Book, Create Student Account, View Issue Records.
Student – can Login, View / Search Books, Issue Book, Return Book, View My Issued Books.

Both actors interact with the same system boundary (the Library Management System).

Sequence Diagrams
Sequence Diagram (sequence_diagram.png) visualizes the flow of the Login process and the Book Issuance process, showing how objects interact (User → UI → Login → DBConnection → MySQL).
PPTX Presentation

The project includes a PowerPoint presentation (Library_Management_OOPs_Design.pptx) that walks through:

Project Overview
OOP concepts (Inheritance, Encapsulation, Abstraction, Polymorphism, Association) with code snippets.
Class Diagram (text‑based representation).
Use Case Diagram.
JavaFX UI layer.
Database layer (MySQL integration).
Summary of OOPs principles applied.

The PPTX file is named Library_Management_OOPs_Design.pptx and is located in the project’s output folder (/outputs/).

📦 Build & Run Checklist
Install JDK 11+ and ensure javac and java are in your PATH.
Install MySQL and create the library_db schema (SQL script above).
Download & unzip the JavaFX SDK.
Place JAR files in lib/ (mysql-connector-j-26.10.0.jar + all JavaFX JARs).
Move all .java files into src/ and create the bin folder.
Run the compile command (see Section 4.4).
Run the application using the command in Section 4.4 (or via launch.json).

If you encounter a NoClassDefFoundError for a JavaFX class, verify that the --module-path points to the correct JavaFX SDK lib folder and that --add-modules javafx.controls,javafx.graphics are present.

📚 Additional Resources
JavaFX Documentation – https://gluonhq.com/products/javafx/
MySQL Connector/J Documentation – https://dev.mysql.com/doc/connector-j/en/
JavaFX Tutorials – https://gluonhq.com/products/javafx/tutorials/
JavaFX Tutorials (official) – https://gluonhq.com/products/javafx/tutorials/
📄 License

This project is provided as‑is under the MIT License. Feel free to modify, extend, and share it, provided you retain the original copyright notice.
