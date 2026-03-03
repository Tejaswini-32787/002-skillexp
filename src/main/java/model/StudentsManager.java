package model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class StudentsManager {

    private final String URL = "jdbc:mysql://localhost:3306/studentdb";
    private final String USER = "root";
    private final String PASSWORD = "Satwik@2006august";

    // INSERT STUDENT
    public String insertStudent(Students s) {
        try {
            // 🔴 THIS LINE WAS MISSING
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            String sql = "INSERT INTO students_simple (rollno, name, dept) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, s.getRollno());
            ps.setString(2, s.getName());
            ps.setString(3, s.getDept());

            ps.executeUpdate();
            con.close();

            return "Student Inserted Successfully";

        } catch (Exception e) {
            e.printStackTrace();
            return "Error: " + e.getMessage();
        }
    }
}
