// PartB_ProductCRUD.java
import java.sql.*;
import java.util.Scanner;

public class PartB_ProductCRUD {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/nimbusdb";
        String user = "root";
        String password = "root";
        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, password);
            con.setAutoCommit(false); // Enable manual transaction control

            while (true) {
                System.out.println("\n--- PRODUCT MENU ---");
                System.out.println("1. Add Product");
                System.out.println("2. View Products");
                System.out.println("3. Update Product");
                System.out.println("4. Delete Product");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");
                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        System.out.print("Enter ProductID: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Product Name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter Price: ");
                        double price = sc.nextDouble();
                        System.out.print("Enter Quantity: ");
                        int qty = sc.nextInt();

                        PreparedStatement insertStmt = con.prepareStatement(
                                "INSERT INTO Product VALUES (?, ?, ?, ?)");
                        insertStmt.setInt(1, id);
                        insertStmt.setString(2, name);
                        insertStmt.setDouble(3, price);
                        insertStmt.setInt(4, qty);
                        insertStmt.executeUpdate();
                        con.commit();
                        System.out.println("✅ Product Added Successfully!");
                        break;

                    case 2:
                        Statement stmt = con.createStatement();
                        ResultSet rs = stmt.executeQuery("SELECT * FROM Product");
                        System.out.println("\nProductID\tProductName\tPrice\tQuantity");
                        System.out.println("-------------------------------------------");
                        while (rs.next()) {
                            System.out.println(rs.getInt(1) + "\t\t" + rs.getString(2) +
                                    "\t" + rs.getDouble(3) + "\t" + rs.getInt(4));
                        }
                        break;

                    case 3:
                        System.out.print("Enter ProductID to Update: ");
                        int uid = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter New Name: ");
                        String newName = sc.nextLine();
                        System.out.print("Enter New Price: ");
                        double newPrice = sc.nextDouble();
                        System.out.print("Enter New Quantity: ");
                        int newQty = sc.nextInt();

                        PreparedStatement updateStmt = con.prepareStatement(
                                "UPDATE Product SET ProductName=?, Price=?, Quantity=? WHERE ProductID=?");
                        updateStmt.setString(1, newName);
                        updateStmt.setDouble(2, newPrice);
                        updateStmt.setInt(3, newQty);
                        updateStmt.setInt(4, uid);
                        updateStmt.executeUpdate();
                        con.commit();
                        System.out.println("✅ Product Updated Successfully!");
                        break;

                        case 4:
                        System.out.print("Enter ProductID to Delete: ");
                        int did = sc.nextInt();

                        PreparedStatement deleteStmt = con.prepareStatement(
                                "DELETE FROM Product WHERE ProductID=?");
                        deleteStmt.setInt(1, did);
                        deleteStmt.executeUpdate();
                        con.commit();
                        System.out.println("🗑 Product Deleted Successfully!");
                        break;

                    case 5:
                        con.close();
                        System.out.println("👋 Exiting Program...");
                        return;

                    default:
                        System.out.println("Invalid Choice! Please try again.");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
