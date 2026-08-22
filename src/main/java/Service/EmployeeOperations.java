package Service;

import Model.Employee;

public interface EmployeeOperations {

    boolean addEmployee(Employee employee);

    boolean deleteEmployee(int id);

    boolean updateEmployee(int id,
                           String name,
                           String department,
                           double salary);

    Employee searchEmployee(int id);

    void viewEmployee();

    boolean isEmployeeIdExists(int id);

}