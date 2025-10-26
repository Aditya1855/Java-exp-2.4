package StudentMVC.view;
import java.util.Scanner;
import StudentMVC.model.Student;
import StudentMVC.controller.StudentController;

public class StudentView {
    public void startApp() throws Exception {
        Scanner sc = new Scanner(System.in);
        StudentController ctrl = new StudentController();

        while (true) {
            System.out.println("\n--- STUDENT MENU ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();
                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();
                    ctrl.addStudent(new Student(id, name, dept, marks));
                    break;

                case 2:
                    ctrl.viewStudents();
                    break;

                case 3:
                    System.out.print("Enter ID to Update: ");
                    int uid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();
                    System.out.print("Enter New Department: ");
                    String newDept = sc.nextLine();
                    System.out.print("Enter New Marks: ");
                    double newMarks = sc.nextDouble();
                    ctrl.updateStudent(uid, newName, newDept, newMarks);
                    break;

                case 4:
                    System.out.print("Enter ID to Delete: ");
                    int did = sc.nextInt();
                    ctrl.deleteStudent(did);
                    break;

                case 5:
                    System.out.println("👋 Exiting Student Management System...");
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
