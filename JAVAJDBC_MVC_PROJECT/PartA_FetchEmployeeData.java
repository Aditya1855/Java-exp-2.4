// PartA_FetchEmployeeData.java
import java.sql.*;

public class PartA_FetchEmployeeData {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/nimbusdb"; // Your DB name
        String user = "root"; // Your MySQL username
        String password = "root"; // Your MySQL password

        try {
            // Step 1: Load the MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 2: Establish Connection
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("✅ Connected to Database!");

            // Step 3: Create Statement
            Statement stmt = con.createStatement();

            // Step 4: Execute SQL Query
            ResultSet rs = stmt.executeQuery("SELECT * FROM Employee");

            // Step 5: Display Results
            System.out.println("\nEmpID\tName\tSalary");
            System.out.println("-----------------------------");
            while (rs.next()) {
                int id = rs.getInt("EmpID");
                String name = rs.getString("Name");
                double salary = rs.getDouble("Salary");
                System.out.println(id + "\t" + name + "\t" + salary);
            }

            // Step 6: Close resources
            rs.close();
            stmt.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
