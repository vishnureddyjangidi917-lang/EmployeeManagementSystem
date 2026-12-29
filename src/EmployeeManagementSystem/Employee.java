package EmployeeManagementSystem;

public class Employee {

    private int employeeId;
    private String employeeName;
    private double employeeSalary;
    private String department;

    public Employee(int employeeId, String employeeName, double employeeSalary, String department) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.employeeSalary = employeeSalary;
        this.department = department;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public double getEmployeeSalary() {
        return employeeSalary;
    }

    public String getDepartment() {
        return department;
    }

    @Override
    public String toString() {
        return "Employee ID: " + employeeId +
               ", Name: " + employeeName +
               ", Salary: " + employeeSalary +
               ", Department: " + department;
    }
}

