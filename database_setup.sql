
CREATE DATABASE IF NOT EXISTS student_db;
USE student_db;

CREATE TABLE IF NOT EXISTS students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    age INT NOT NULL,
    branch VARCHAR(50) NOT NULL,
    cgpa DOUBLE NOT NULL
);

INSERT INTO students (name, age, branch, cgpa) VALUES
('Meghana', 20, 'CSE', 9.6),
('Rahul', 21, 'ECE', 8.9);
