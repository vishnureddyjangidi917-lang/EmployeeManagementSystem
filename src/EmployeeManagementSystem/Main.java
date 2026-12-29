package EmployeeManagementSystem;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EmployeeManager manager = new EmployeeManager();

        int choice;

        do {
            System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Display Employees");
            System.out.println("3. Search Employee By ID");
            System.out.println("4. Search Employee By Name");
            System.out.println("5. Search By Department");
            System.out.println("6. Display Collections");
            System.out.println("7. Total Employees");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    System.out.print("Enter Employee ID: ");
                    int id = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Employee Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Employee Salary: ");
                    double salary = Double.parseDouble(sc.nextLine());

                    System.out.print("Enter Department: ");
                    String department = sc.nextLine();

                    Employee emp = new Employee(id, name, salary, department);
                    manager.addEmployee(emp);
                    break;

                case 2:
                    manager.displayEmployees();
                    break;

                case 3:
                    System.out.print("Enter Employee ID: ");
                    int searchId = Integer.parseInt(sc.nextLine());
                    manager.searchEmployee(searchId);
                    break;

                case 4:
                    System.out.print("Enter Employee Name: ");
                    String searchName = sc.nextLine();
                    manager.searchEmployee(searchName);
                    break;

                case 5:
                    System.out.print("Enter Department: ");
                    String searchDepartment = sc.nextLine();
                    manager.searchByDepartment(searchDepartment);
                    break;

                case 6:
                    manager.displayCollections();
                    break;

                case 7:
                    manager.displayTotalEmployees();
                    break;

                case 0:
                    System.out.println("Thank you for using Employee Management System!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 0);

        sc.close();
    }
}

