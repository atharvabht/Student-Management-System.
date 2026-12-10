# Student-Management-System.
A console-based Student Management System built using Core Java.


Student Management System (Core Java)

A beginner-friendly, menu-driven console application developed using Core Java to manage student records. This project demonstrates fundamental Java programming concepts and basic CRUD (Create, Read, Update, Delete) operations.

Features

- Add new student records with automatically generated IDs.
- View all registered students.
- Search for students using their unique ID.
- Update student name, course, and marks.
- Delete student records.
- Calculate student grades based on marks.
- Validate user inputs and marks (0–100).
- Handle invalid inputs using basic exception handling.

Technologies Used

- Java (JDK 17 or later)
- Core Java
- Object-Oriented Programming (OOP)
- ArrayList
- VS Code / IntelliJ IDEA (optional IDE)

Concepts Demonstrated

- Classes and Objects
- Encapsulation
- Constructors and Methods
- Getters and Setters
- ArrayList and Iteration
- Conditional Statements
- Switch Expressions
- Loops and Input Validation
- Exception Handling

Project Structure

Student-Management-System/
│
├── src/
│   ├── Student.java
│   └── StudentManagementSystem.java
│
└── README.md

How to Run

Step 1: Install Java JDK 17 or later.

Step 2: Clone the repository.

git clone https://github.com/YOUR-USERNAME/Student-Management-System.git

Step 3: Navigate to the project directory.

cd Student-Management-System

Step 4: Compile the Java files.

javac -d out src/Student.java src/StudentManagementSystem.java

Step 5: Run the application.

java -cp out StudentManagementSystem

Application Workflow

1. Launch the application.
2. Select an operation from the menu.
3. Add, view, search, update, or delete student records.
4. Enter the required student information.
5. View the updated records.

Current Limitation

Student records are stored in an in-memory ArrayList. Therefore, all records are cleared when the application exits. Database integration and permanent data storage are not implemented.

Future Improvements

- Integrate MySQL for permanent data storage.
- Develop a graphical user interface.
- Add student login and authentication.
- Generate student performance reports.

Author

Atharva Bhatt

A personal Java practice project developed to strengthen Core Java, object-oriented programming, and problem-solving skills.