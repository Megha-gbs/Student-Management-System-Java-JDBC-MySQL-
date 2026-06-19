// DBConnection.java
// This class's ONLY job is to create and return a connection to MySQL
// Keeping this separate is good practice - "Single Responsibility Principle"

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/student_db";
    private static final String USER = "root";
    private static final String PASSWORD = "YOUR_PASSWORD_HERE"; //

    public static Connection getConnection() {
        Connection conn = null;
        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            conn = DriverManager.getConnection(URL, USER, PASSWORD);

        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found! Did you add the connector JAR?");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Connection failed! Check your URL/username/password.");
            e.printStackTrace();
        }
        return conn;
    }
}
