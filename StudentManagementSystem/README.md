# Student Management System (Core Java)

A beginner-friendly, menu-driven console application for maintaining student records. This is a small personal practice project built with Core Java; it is not a production database-backed system.

## Features
- Add a student and assign an automatically generated ID
- View all student records
- Search for a student by ID
- Update a student's name, course, or marks
- Delete a student record
- Calculate a grade from marks
- Validate menu input and marks (0–100)

## Concepts demonstrated
- Classes and objects
- Encapsulation using private fields, getters, and setters
- Constructors and methods
- ArrayList and iteration
- Conditional logic and switch expressions
- Loops and input validation
- Basic exception handling

## Requirements
- Java JDK 17 or later

## Run the application
From the project folder:

```bash
javac -d out src/Student.java src/StudentManagementSystem.java
java -cp out StudentManagementSystem
```

## Important limitation
Records are stored in an in-memory `ArrayList`. They are cleared when the application exits. File or database persistence is not implemented.

## Suggested manual test
1. Add a student with a name, course, and marks.
2. View all records and note the generated ID.
3. Search for that ID.
4. Update the student's course or marks.
5. Delete the student and view the records again.
6. Try invalid marks (for example, 120) and a non-numeric menu choice to check validation.
