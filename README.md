# Student Management System (Java + JDBC + MySQL)

A console-based CRUD application demonstrating Java, JDBC, and MySQL integration.
Built to learn JDBC fundamentals before applying for Java Developer internships.

## Tech Stack
- Java (Core + OOP)
- JDBC (Java Database Connectivity)
- MySQL

## Project Structure
```
StudentManagementSystem/
├── database_setup.sql      <- Run this first in MySQL Workbench
├── src/
│   ├── Student.java        <- Model class (POJO)
│   ├── DBConnection.java   <- Handles DB connection
│   ├── StudentDAO.java     <- All JDBC CRUD operations (MAIN file to study)
│   └── Main.java           <- Console menu to run the app
```

## Setup Instructions

### Step 1 — Set up MySQL Database
1. Open MySQL Workbench
2. Run the script in `database_setup.sql`
3. This creates `student_db` database and `students` table

### Step 2 — Download MySQL JDBC Connector
1. Download from: https://dev.mysql.com/downloads/connector/j/
2. Choose "Platform Independent" → download the .zip
3. Extract it, you'll find a file like `mysql-connector-j-8.x.x.jar`

### Step 3 — Set up project in IntelliJ IDEA
1. Open IntelliJ → New Project → Java
2. Copy all files from `src/` folder into your project's `src/` folder
3. Add the JAR as a library:
   - File → Project Structure → Libraries → + → Java
   - Select the `mysql-connector-j-8.x.x.jar` file you downloaded
   - Click Apply → OK

### Step 4 — Update DB credentials
In `DBConnection.java`, change:
```java
private static final String PASSWORD = "your_mysql_password";
```
to your actual MySQL root password.

### Step 5 — Run the project
Run `Main.java` — you'll see a menu in the console to Add/View/Update/Delete students.

## What This Project Demonstrates (for your resume/interview)
- JDBC — Connection, PreparedStatement, Statement, ResultSet
- CRUD operations — Create, Read, Update, Delete
- PreparedStatement usage to prevent SQL Injection
- OOP principles — encapsulation, POJO design
- DAO design pattern — separating database logic from business logic
- try-with-resources — proper resource management
- Exception handling — SQLException handling

## How to talk about this in an interview
"I built a Student Management System using core Java and JDBC to understand
how Java applications interact with relational databases. I implemented the DAO
pattern to separate database logic, used PreparedStatement to prevent SQL
injection, and handled all CRUD operations with proper exception handling."
