# Online Examination System 📝

## Internship Task

This project is developed as part of the **Java Programming Internship** at Oasis Infobyte.

## Project Overview

The **Online Examination System** is a console-based Java application that simulates a basic online test platform. The system allows users to log in using their credentials, update their profile and password, take a multiple-choice question (MCQ) exam, and view their results.

The exam includes a **timer-based feature** that automatically submits the test when the time limit is reached. This project demonstrates the implementation of **Object-Oriented Programming (OOP)** concepts and basic Java programming techniques.

---

## Features

* User login authentication
* Update profile and password
* Multiple-choice questions (MCQs)
* Timer-based exam with auto submission
* Score calculation and result display
* Logout and session termination

---

## Modules

### Login Module

The user must log in using a valid **User ID and Password** before accessing the examination system.

Default Login Credentials:

User ID: `student`
Password: `1234`

---

### Profile Update Module

Users can update their:

* User ID
* Password

This helps simulate profile management functionality.

---

### Examination Module

The system displays **MCQ-based questions** with four options.
The user selects the correct answer by entering the corresponding option number.

---

### Timer and Auto Submit

The exam runs with a **fixed time limit (60 seconds)**.
If the user exceeds the time limit, the system automatically submits the exam.

---

### Result Module

After completing the exam, the system calculates the total score and displays it.

---

### Logout Module

Allows the user to safely end the session and exit the program.

---

## Technologies Used

* Java
* Object-Oriented Programming (OOP)
* Java Collections Framework
* Scanner class for user input
* Console-based interface

---

## Project Structure

```
OnlineExamSystem.java
README.md
```

---

## How to Run the Project

### 1. Clone the repository

```
git clone https://github.com/yourusername/online-exam-system.git
```

### 2. Navigate to the project folder

```
cd online-exam-system
```

### 3. Compile the Java program

```
javac OnlineExamSystem.java
```

### 4. Run the program

```
java OnlineExamSystem
```

---

## Example Workflow

1. User launches the application.
2. System asks for **User ID and Password**.
3. After successful login, the user can:

   * Update profile
   * Start the exam
   * Logout
4. When the exam starts:

   * Questions are displayed one by one
   * User selects the correct answer
   * Timer monitors exam duration
5. After submission, the system displays the **final score**.

---

## Learning Outcomes

This project demonstrates:

* Java programming fundamentals
* Object-Oriented Programming concepts
* List and collection handling
* User authentication logic
* Timer-based execution
* Console application design

---

## Author

**Bindu Sri Shankar**

---

## Internship Provider

Oasis Infobyte
