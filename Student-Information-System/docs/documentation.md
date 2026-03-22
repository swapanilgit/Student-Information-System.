# 📘 Student Information System - Documentation

## 📌 Project Overview
The Student Information System is a console-based Java application that allows users to manage student records efficiently. It demonstrates core Java programming concepts such as classes, objects, collections, input handling, and basic error management.

---

## 🎯 Objectives
- Understand Java fundamentals (OOP, methods, control flow)
- Implement CRUD operations (Create, Read, Update, Delete)
- Practice user input handling using Scanner
- Apply data validation and error handling

---

## 🏗️ System Design

### 🔹 Class: Student
Represents a student entity with the following attributes:

| Attribute   | Type    | Description              |
|------------|--------|--------------------------|
| name       | String | Student's full name      |
| age        | int    | Student's age            |
| grade      | double | Student's grade (0–100)  |
| studentId  | String | Unique student ID        |
| contact    | String | Contact information      |

### 🔹 Methods:
- getters() → Retrieve values
- setters() → Update values with validation
- displayInfo() → Display student details

---

### 🔹 Class: StudentInformationSystem
Main class that controls program execution and user interaction.

#### Responsibilities:
- Manage student records using ArrayList
- Provide menu-driven interface
- Handle user input
- Perform CRUD operations

---

## ⚙️ Features

### ✅ 1. Add Student
- Takes user input
- Creates new student object
- Stores in ArrayList

### ✅ 2. View All Students
- Displays all records in formatted table
- Handles empty list case

### ✅ 3. Search Student
- Search by:
  - Student ID
  - Name (partial match supported)

### ✅ 4. Update Student
- Modify existing student details
- Validates new input

### ✅ 5. Delete Student
- Removes student using ID
- Uses Iterator for safe removal

---

## 🔐 Data Validation

| Field | Validation Rule |
|------|----------------|
| Age  | Must be > 0 |
| Grade | Must be between 0–100 |

---

## ⚠️ Error Handling
- Uses try-catch blocks to handle invalid input
- Prevents program crashes from wrong data types
- Provides user-friendly error messages

---

## 🧠 Concepts Used
- Object-Oriented Programming (OOP)
- Classes & Objects
- Encapsulation
- ArrayList (Dynamic Storage)
- Loops & Conditional Statements
- Exception Handling
- Scanner (User Input)

---

## 🔄 Program Flow

1. Display menu
2. Take user input
3. Perform selected operation
4. Repeat until user exits

---

## 📊 Sample Interaction
=== STUDENT INFORMATION SYSTEM ===

1. Add Student
2. View Students
3. Search Student
4. Update Student
5. Delete Student
6. Exit


---

## 📌 Limitations
- Data is not saved permanently (lost after program ends)
- Console-based UI (no graphical interface)
- No authentication system

---

## 🚀 Future Enhancements
- File storage (save/load data)
- GUI using Java Swing or JavaFX
- Database integration (MySQL)
- Login system
- Export data to CSV

---

## 🧪 Testing

### Sample Test Cases:
- Add valid student → Should succeed
- Add invalid age → Should show error
- Search non-existing student → Should show "not found"
- Delete student → Should remove successfully

---

## 👨‍💻 Author
Developed as part of Java Week 1 Learning Project