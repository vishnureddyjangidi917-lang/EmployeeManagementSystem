package EmployeeManagementSystem;
import java.util.*;

public class EmployeeManager implements EmployeeOperations {

    ArrayList<Employee> employees = new ArrayList<>();
    HashSet<Integer> employeeIds = new HashSet<>();
    HashMap<Integer, Employee> employeeMap = new HashMap<>();

    // Add Employee
    @Override
    public void addEmployee(Employee employee) {

        if (employeeIds.contains(employee.getEmployeeId())) {
            System.out.println("Employee ID already exists!");
            return;
        }

        employees.add(employee);
        employeeIds.add(employee.getEmployeeId());
        employeeMap.put(employee.getEmployeeId(), employee);
        System.out.println("Employee added successfully!");
    }

    // Display Employees
    @Override
    public void displayEmployees() {

        if (employees.isEmpty()) {
            System.out.println("No employees found!");
            return;
        }

        for (Employee emp : employees) {
            System.out.println(emp);
        }
    }

    // Search Employee By ID
    @Override
    public void searchEmployee(int employeeId) {

        if (employeeMap.containsKey(employeeId)) {
            System.out.println(employeeMap.get(employeeId));
        } else {
            System.out.println("Employee not found!");
        }
    }

    // Search Employee By Name
    @Override
    public void searchEmployee(String employeeName) {

        boolean found = false;

        for (Employee emp : employees) {
            if (emp.getEmployeeName().equalsIgnoreCase(employeeName)) {
                System.out.println(emp);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Employee not found!");
        }
    }

    // Search By Department
    @Override
    public void searchByDepartment(String department) {

        boolean found = false;

        for (Employee emp : employees) {
            if (emp.getDepartment().equalsIgnoreCase(department)) {
                System.out.println(emp);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No employees in this department!");
        }
    }

    // Display Collections
    @Override
    public void displayCollections() {

        System.out.println("ArrayList: " + employees);
        System.out.println("HashSet: " + employeeIds);
        System.out.println("HashMap: " + employeeMap);
    }

    // Total Employees
    @Override
    public void displayTotalEmployees() {
        System.out.println("Total Employees: " + employees.size());
    }
}

