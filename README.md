# Task 1: Employee Management System (Core Java Project)

A robust, console-based Employee Management System (EMS) designed and implemented using Core Java. This project demonstrates core Object-Oriented Programming (OOP) concepts, collection frameworks, and robust user input exception handling.

---

## 🌟 Features Implemented

1. **Add Employee**: Create new employee records (ID, Name, and Department).
   - **ID Validation**: Rejects non-numeric, zero, negative, or duplicate employee IDs.
   - **Fields Validation**: Rejects empty strings for employee names and departments.
2. **View Employees**: Displays a beautifully formatted, auto-aligned ASCII table containing all active employee records.
3. **Search Employee by ID**: Instantly search for any employee using their unique ID.
4. **Update Employee Department**: Locate an existing employee and update their department info.
5. **Robust Exception Handling**: Custom console scanner helper methods prevent crash-loops caused by `InputMismatchException` (e.g. when typing text in numeric choice fields).

---

## 📂 Project Structure

```text
Task 1/
│
├── Employee.java       # Represents the Employee data model (encapsulated fields)
├── EmployeeApp.java    # Main driver file containing the application logic & menu-driven loop
└── README.md           # Documentation and step-by-step instructions
```

---

## 🛠️ Compilation & Execution

To run this application locally, ensure you have **Java Development Kit (JDK)** installed. The system has been validated on **Java 25 (LTS)**.

### Step 1: Navigate to the Task Directory
Open a terminal (PowerShell, Command Prompt, or Bash) and run:
```bash
cd "c:/Users/mayur/Desktop/Inrernsheep/Task 1"
```

### Step 2: Compile the Java Files
Compile both Java source files using the `javac` compiler:
```bash
javac Employee.java EmployeeApp.java
```

### Step 3: Run the Application
Start the compiled bytecode application using the `java` runtime runner:
```bash
java EmployeeApp
```

---

## 💡 Concepts Demonstrated

- **Encapsulation**: Private instance variables (`id`, `name`, `department`) in the `Employee` class, accessed and updated only via public getters and setters.
- **Classes and Objects**: Separate driver class (`EmployeeApp`) handling logic and representation class (`Employee`) mapping real-world entities.
- **Collections Framework**: Managed records dynamically using `ArrayList<Employee>`, avoiding size limitations of static arrays.
- **Data Validation & Flow Control**: Applied checks (using custom loops, `try-catch` structures, and `Integer.parseInt`) to maintain dataset integrity.

---

## 📋 Sample Interaction Trace

Below is an actual console log showcasing all functionalities and input validation rules:

```text
==================================================
     Welcome to Employee Management System        
==================================================

--- MAIN MENU ---
1. Add Employee
2. View Employees
3. Search Employee by ID
4. Update Department
5. Exit
Enter your choice (1-5): 2

------------------------------------------------
No employees found in the system.
------------------------------------------------

--- MAIN MENU ---
1. Add Employee
2. View Employees
3. Search Employee by ID
4. Update Department
5. Exit
Enter your choice (1-5): 1

--- Add New Employee ---
Enter Employee ID (positive integer): 101
Enter Employee Name: Alice Smith
Enter Department: Engineering

SUCCESS: Employee added successfully.

--- MAIN MENU ---
1. Add Employee
2. View Employees
3. Search Employee by ID
4. Update Department
5. Exit
Enter your choice (1-5): 1

--- Add New Employee ---
Enter Employee ID (positive integer): 102
Enter Employee Name: Bob Jones
Enter Department: HR

SUCCESS: Employee added successfully.

--- MAIN MENU ---
1. Add Employee
2. View Employees
3. Search Employee by ID
4. Update Department
5. Exit
Enter your choice (1-5): 1

--- Add New Employee ---
Enter Employee ID (positive integer): 101
Error: An employee with ID 101 already exists. Try another ID.
Enter Employee ID (positive integer): 103
Enter Employee Name: Charlie Brown
Enter Department: Marketing

SUCCESS: Employee added successfully.

--- MAIN MENU ---
1. Add Employee
2. View Employees
3. Search Employee by ID
4. Update Department
5. Exit
Enter your choice (1-5): 1

--- Add New Employee ---
Enter Employee ID (positive integer): abc
Error: Invalid number format. Please enter a valid integer.
Enter Employee ID (positive integer): 104
Enter Employee Name: David Miller
Enter Department: Sales

SUCCESS: Employee added successfully.

--- MAIN MENU ---
1. Add Employee
2. View Employees
3. Search Employee by ID
4. Update Department
5. Exit
Enter your choice (1-5): 2

==================================================
                 EMPLOYEE DATABASE                
==================================================
| ID       | Name                 | Department      |
--------------------------------------------------
| 101      | Alice Smith          | Engineering     |
| 102      | Bob Jones            | HR              |
| 103      | Charlie Brown        | Marketing       |
| 104      | David Miller         | Sales           |
==================================================

--- MAIN MENU ---
1. Add Employee
2. View Employees
3. Search Employee by ID
4. Update Department
5. Exit
Enter your choice (1-5): 3

--- Search Employee ---
Enter Employee ID to search: 102

--- Employee Details ---
ID:         102
Name:       Bob Jones
Department: HR
-------------------------

--- MAIN MENU ---
1. Add Employee
2. View Employees
3. Search Employee by ID
4. Update Department
5. Exit
Enter your choice (1-5): 3

--- Search Employee ---
Enter Employee ID to search: 999

Error: Employee with ID 999 not found.

--- MAIN MENU ---
1. Add Employee
2. View Employees
3. Search Employee by ID
4. Update Department
5. Exit
Enter your choice (1-5): 4

--- Update Department ---
Enter Employee ID to update: 102
Current details: Bob Jones (HR)
Enter New Department: Talent Acquisition

SUCCESS: Department updated successfully.

--- MAIN MENU ---
1. Add Employee
2. View Employees
3. Search Employee by ID
4. Update Department
5. Exit
Enter your choice (1-5): 2

==================================================
                 EMPLOYEE DATABASE                
==================================================
| ID       | Name                 | Department      |
--------------------------------------------------
| 101      | Alice Smith          | Engineering     |
| 102      | Bob Jones            | Talent Acquisition |
| 103      | Charlie Brown        | Marketing       |
| 104      | David Miller         | Sales           |
==================================================

--- MAIN MENU ---
1. Add Employee
2. View Employees
3. Search Employee by ID
4. Update Department
5. Exit
Enter your choice (1-5): 5

Thank you for using Employee Management System. Goodbye!
```
