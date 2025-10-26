package StudentMVC.controller;
import java.sql.*;
import StudentMVC.model.Student;

public class StudentController {
    private Connection con;

    public StudentController() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/nimbusdb", "root", "root");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void addStudent(Student s) throws SQLException {
        PreparedStatement ps = con.prepareStatement("INSERT INTO Student VALUES (?, ?, ?, ?)");
        ps.setInt(1, s.getStudentID());
        ps.setString(2, s.getName());
        ps.setString(3, s.getDepartment());
        ps.setDouble(4, s.getMarks());
        ps.executeUpdate();
        System.out.println("✅ Student Added Successfully!");
    }

    public void viewStudents() throws SQLException {
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM Student");
        System.out.println("\nID\tName\tDepartment\tMarks");
        System.out.println("----------------------------------");
        while (rs.next()) {
            System.out.println(rs.getInt(1) + "\t" + rs.getString(2) + "\t" +
                               rs.getString(3) + "\t" + rs.getDouble(4));
        }
    }

    public void updateStudent(int id, String name, String dept, double marks) throws SQLException {
        PreparedStatement ps = con.prepareStatement(
            "UPDATE Student SET Name=?, Department=?, Marks=? WHERE StudentID=?");
        ps.setString(1, name);
        ps.setString(2, dept);
        ps.setDouble(3, marks);
        ps.setInt(4, id);
        ps.executeUpdate();
        System.out.println("✅ Student Updated Successfully!");
    }

    public void deleteStudent(int id) throws SQLException {
        PreparedStatement ps = con.prepareStatement("DELETE FROM Student WHERE StudentID=?");
        ps.setInt(1, id);
        ps.executeUpdate();
        System.out.println("🗑 Student Deleted Successfully!");
    }
}
