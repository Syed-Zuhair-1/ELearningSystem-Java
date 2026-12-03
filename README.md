# LearnHub E-Learning System (Console Version)

Software Design & Analysis – Assignment 4 (Java implementation of the Assignment 3 class diagram)

- **Student:** Syed Zuhair Asim
- **Registration / Roll No.:** 24P-0584 (Section BCS-9A)
- **Language / IDE:** Java (JDK 17+), Eclipse IDE
- **Libraries:** none (only `java.util.Scanner` for console input)

## About the project

A console-based E-Learning platform. Students register, enroll in courses and pay
(card or mobile wallet), study lessons, take a quiz and receive a certificate.
Instructors create courses, and admins can view and approve them.

## Project structure

```
ELearningSystem/
├── README.md
└── src/
    ├── model/   (all system classes)
    └── main/    (Main.java - program entry point)
```

## List of classes

| Class | Type | Package | Purpose |
|---|---|---|---|
| `User` | abstract class | model | Parent of all users; abstract `getRole()` and `showDashboard()` |
| `Student` | concrete (extends User) | model | Learner; loyalty discount, level tracking |
| `Instructor` | concrete (extends User) | model | Teacher who creates courses |
| `Admin` | concrete (extends User) | model | Manages the platform, approves courses |
| `Course` | concrete | model | Course with price, seats, `Lesson[]`, `Instructor` and `Quiz` (composition) |
| `Lesson` | concrete | model | One lesson inside a course |
| `Quiz` | concrete | model | Quiz with a `Question[]` array; evaluates answers |
| `Question` | concrete | model | One multiple-choice question |
| `Enrollment` | concrete | model | Links a Student to a Course; progress, quiz result, certificate |
| `Payable` | interface | model | Contract for payment methods |
| `CardPayment` | concrete (implements Payable) | model | Pay by card |
| `MobilePayment` | concrete (implements Payable) | model | Pay by mobile wallet (EasyPaisa / JazzCash) |
| `Certificate` | concrete | model | Certificate issued after completion |
| `ELearningSystem` | concrete | model | Manager class holding the arrays and main operations |
| `Main` | concrete | main | Console menu and program entry point |

## How to run

### In Eclipse
1. Clone or extract the repository.
2. `File > Import > General > Existing Projects into Workspace`, choose the project folder, click `Finish`.
3. Right-click `src/main/Main.java` → `Run As > Java Application`.
4. Use the console at the bottom: type a menu number and press Enter.

### From the command line
```
javac -d out src/model/*.java src/main/Main.java
java -cp out main.Main
```

## Sample data (loaded at start-up)

- Students: ID 1 (Ali Raza), ID 2 (Sara Malik)
- Instructors: ID 101 (Dr. Ahmed Khan), ID 102 (Ms. Fatima Noor); Admin: ID 901
- Courses 1–4 (course 4 has only **1 seat**, used to demonstrate the "course is full" check)

## Quick demo

1. Menu **1** – register a new student (you receive Student ID 3).
2. Menu **3** – enroll in Course 1, pay with a 16-digit card number (e.g. `4111111111111111`).
3. Menu **4** – complete all 4 lessons (repeat 4 times).
4. Menu **5** – take the quiz (correct answers for Course 1: `2`, `3`, `3`).
5. Menu **7** – get the certificate.
# LearnHub – E-Learning Management System

## Assignment 5 – Software Design & Analysis

### Project Overview
LearnHub is a Java-based E-Learning Management System developed using Object-Oriented Programming and SOLID design principles.

### Technologies
- Java
- Java Swing
- Object-Oriented Programming
- Eclipse IDE

### Project Packages and Classes

**1. model**
- User
- Student
- Instructor
- Admin
- Course
- Lesson
- Quiz
- Question
- Enrollment
- Certificate
- Payable
- CardPayment
- MobilePayment

**2. service**
- LearnHubService
- PaymentFactory
- DefaultPaymentFactory

**3. ui**
- LearnHubFrame

**4. main**
- Main
### Features
- Student Registration
- Course Management
- Course Enrollment
- Payment Processing
- Lesson Completion
- Learning Progress Tracking
- Certificate Generation

### SOLID Principles
- Single Responsibility Principle (SRP)
- Open/Closed Principle (OCP)
- Liskov Substitution Principle (LSP)
- Interface Segregation Principle (ISP)
- Dependency Inversion Principle (DIP)
  
  ## SOLID Principles Summary

- **SRP (Single Responsibility Principle):** Each class has one main responsibility. GUI tasks are separated from business logic.
- **OCP (Open/Closed Principle):** New payment methods can be added without modifying existing payment logic.
- **LSP (Liskov Substitution Principle):** Subclasses can be used wherever their parent class is expected.
- **ISP (Interface Segregation Principle):** Classes depend only on the interfaces they need, such as Payable.
- **DIP (Dependency Inversion Principle):** High-level components depend on abstractions rather than concrete implementations.

### Screenshots
### Component Diagram
![Component Diagram](comp.PNG)

### Dependency Inversion Principle
![DIP](dip.PNG)

### Course Enrollment
![Course Enrollment](enrollcourse.PNG)

### Error State
![Error State](errorstate.PNG)

### GUI Concepts
![GUI Concepts](guicons.PNG)

### Inheritance
![Inheritance](inh.PNG)

### Instructor
![Instructor](instructor.PNG)

### Learning
![Learning](learning.PNG)

### Main Class
![Main Class](main.PNG)

### Mobile Banking
![Mobile Banking](mb.PNG)

### Payable Interface
![Payable](payable.PNG)

### Print Menu
![Print Menu](printmenu.PNG)

### Registration
![Registration](reg.PNG)

### Register Student
![Register Student](registerstudent.PNG)

### User Java Part 1
![User Java Part 1](userjavapart1.PNG)

### User Java Part 2
![User Java Part 2](userjavapart2.PNG)

### How to Run
1. Import the project into Eclipse.
2. Open the main package.
3. Run Main.java.

   ## GUI Screenshots

### Dashboard
![Dashboard](ss1.PNG)

### Student Registration
![Student Registration](ss2.PNG)
### Course Enrollment
![Course Enrollment](ss3.PNG)













### Course Enrollment
![Course Enrollment](ss3.PNG)
