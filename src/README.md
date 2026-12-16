# Student Attendance Management System

## Project Description
The Student Attendance Management System is a Java-based application used to manage student details and maintain daily attendance records.

It uses MySQL to store student information and attendance records.

## Technologies Used
- Java
- MySQL
- JDBC
- VS Code
- MySQL Workbench

## Features
1. Add Student
2. View Students
3. Mark Attendance
4. View Attendance Records
5. Calculate Attendance Percentage
6. Search Student by Roll Number
7. Input Validation
8. Prevent Duplicate Attendance

## Database
Database Name: student_attendance

Tables:
- Students
- Attendance

## Project Structure
```text
Student-Attendance-Management-System/
│
├── database/
│   └── attendance.sql
│
├── src/
│   ├── Main.java
│   ├── Student.java
│   ├── StudentDAO.java
│   ├── DBConnection.java
│   └── lib/
│       └── mysql-connector-j-26.10.0.jar
│
└── README.md
```

## How to Run
1. Install Java JDK.
2. Install MySQL Server and MySQL Workbench.
3. Create the student_attendance database.
4. Execute the SQL script in the database folder.
5. Add MySQL Connector/J to the Java classpath.
6. Configure the database connection in DBConnection.java.
7. Run Main.java.

## Author
Divya
