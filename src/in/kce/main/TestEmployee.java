package in.kce.main;

import java.util.Scanner;

import in.kce.bean.Employee;
import in.kce.service.EmployeeService;

public class TestEmployee {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EmployeeService service = new EmployeeService();

        while (true) {

            System.out.println("\n===== EMPLOYEE MANAGEMENT =====");
            System.out.println("1. Save Employee");
            System.out.println("2. Update Employee");
            System.out.println("3. Delete Employee");
            System.out.println("4. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

            case 1:

                System.out.print("Enter Employee ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Employee Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Designation: ");
                String desig = sc.nextLine();

                boolean saveResult =
                        service.saveEmployee(id, name, desig);

                if (saveResult)
                    System.out.println("Employee saved successfully");
                else
                    System.out.println("Employee save failed");

                break;

            case 2:

                System.out.print("Enter employee ID: ");
                int updateId = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter new employee name: ");
                String updateName = sc.nextLine();

                System.out.print("Enter new designation: ");
                String updateDesig = sc.nextLine();

                boolean updateResult =
                        service.updateEmployee(updateId, updateName, updateDesig);

                if (updateResult)
                    System.out.println("Employee updated successfully");
                else
                    System.out.println("Employee update failed");

                break;

            case 3:

                System.out.print("Enter employee ID to delete: ");
                int deleteId = sc.nextInt();

                boolean deleteResult =
                        service.deleteEmployee(deleteId);

                if (deleteResult)
                    System.out.println("Employee deleted successfully");
                else
                    System.out.println("notfound");

                break;

            case 4:

                System.out.println("exit...");
                sc.close();
                System.exit(0);
                break;

            default:
                System.out.println("Invalid Choice");
            }
        }
    }
}