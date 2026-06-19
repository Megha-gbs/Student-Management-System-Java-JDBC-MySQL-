// StudentDAO.java
// DAO = Data Access Object
// This class contains ALL the JDBC code - every database operation goes through here.
// This is the MAIN file to study for understanding JDBC!

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    // ============================================
    // 1. CREATE - Add a new student to the database
    // ============================================
    public void addStudent(Student student) {
        // SQL with ? placeholders - this is called a "PreparedStatement"
        // ALWAYS use PreparedStatement instead of writing raw values directly in SQL
        // (writing raw values = SQL Injection vulnerability!)
        String sql = "INSERT INTO students (name, age, branch, cgpa) VALUES (?, ?, ?, ?)";

        // try-with-resources: automatically closes connection + statement when done
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // Fill in the ? placeholders in order (index starts at 1, NOT 0!)
            ps.setString(1, student.getName());
            ps.setInt(2, student.getAge());
            ps.setString(3, student.getBranch());
            ps.setDouble(4, student.getCgpa());

            // executeUpdate() is used for INSERT, UPDATE, DELETE (anything that changes data)
            // It returns number of rows affected
            int rowsInserted = ps.executeUpdate();

            if (rowsInserted > 0) {
                System.out.println("Student added successfully!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ============================================
    // 2. READ - Get ALL students from the database
    // ============================================
    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             // executeQuery() is used for SELECT (reading data)
             // It returns a ResultSet - basically a table of results we loop through
             ResultSet rs = stmt.executeQuery(sql)) {

            // rs.next() moves to the next row, returns false when no more rows
            while (rs.next()) {
                Student s = new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("branch"),
                        rs.getDouble("cgpa")
                );
                students.add(s);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return students;
    }

    // ============================================
    // 3. READ - Get ONE student by id
    // ============================================
    public Student getStudentById(int id) {
        String sql = "SELECT * FROM students WHERE id = ?";
        Student student = null;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    student = new Student(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getInt("age"),
                            rs.getString("branch"),
                            rs.getDouble("cgpa")
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return student;
    }

    // ============================================
    // 4. UPDATE - Update an existing student's CGPA
    // ============================================
    public void updateStudentCgpa(int id, double newCgpa) {
        String sql = "UPDATE students SET cgpa = ? WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDouble(1, newCgpa);
            ps.setInt(2, id);

            int rowsUpdated = ps.executeUpdate();

            if (rowsUpdated > 0) {
                System.out.println("Student CGPA updated successfully!");
            } else {
                System.out.println("No student found with id " + id);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ============================================
    // 5. DELETE - Remove a student by id
    // ============================================
    public void deleteStudent(int id) {
        String sql = "DELETE FROM students WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            int rowsDeleted = ps.executeUpdate();

            if (rowsDeleted > 0) {
                System.out.println("Student deleted successfully!");
            } else {
                System.out.println("No student found with id " + id);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
