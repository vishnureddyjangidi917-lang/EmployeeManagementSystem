package EmployeeManagementSystem;

public interface EmployeeOperations {

    void addEmployee(Employee employee);

    void displayEmployees();

    void searchEmployee(int employeeId);

    void searchEmployee(String employeeName);

    void searchByDepartment(String department);

    void displayCollections();

    void displayTotalEmployees();

}


