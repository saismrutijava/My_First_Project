# Student Management System (Java)

A beginner-friendly, menu-driven Student Management System built with Core Java.

## Features
- Add a student
- View all students
- Search by student ID
- Update a student's name and marks
- Delete a student
- Automatically calculate a grade from marks
- Validate menu input and marks (0 to 100)
- Prevent duplicate student IDs

## Requirements
- JDK 8 or later
- VS Code (optional) or any Java IDE

## Project files
- `Student.java` — student data, getters/setters, grade calculation and display
- `StudentManagementSystem.java` — menu and student management operations

## Run from the terminal
Open a terminal in this project folder and run:

```bash
javac Student.java StudentManagementSystem.java
java StudentManagementSystem
```

In VS Code, you can also open the folder and run `StudentManagementSystem.java` using the Java extensions.

## Important note
This beginner version stores records in an `ArrayList` in memory. Student records are cleared when the application closes. File or database storage can be added in a later version.

## Grade scale
| Marks | Grade |
|---|---|
| 90–100 | A+ |
| 80–89 | A |
| 70–79 | B |
| 60–69 | C |
| 40–59 | D |
| 0–39 | Fail |

## Developed by
Sai Smruti Palai
