package Service;

import Model.Employee;
import Repository.EmployeeRepository;
import Utility.Validation;

import java.util.ArrayList;


public class EmployeeService implements EmployeeOperations {

    private ArrayList<Employee> employees;

    private EmployeeRepository repository = new EmployeeRepository();

    public EmployeeService() {

        employees = repository.loadEmployees();

    }


    public boolean isEmployeeIdExists(int id) {

        for (Employee emp : employees) {

            if (emp.getId() == id) {
                return true;
            }
        }

        return false;
    }


    public boolean addEmployee(Employee employee) {

        if (!Validation.isValidName(employee.getName())) {

            return false;
        }
        if (!Validation.isValidDepartment(employee.getDepartment())) {

            return false;
        }
        if (!Validation.isValidSalary(employee.getSalary())) {

            return false;
        }

        employees.add(employee);
        repository.saveEmployees(employees);
        return true;
    }


    public boolean deleteEmployee(int id) {

        for (Employee emp : employees) {

            if (emp.getId() == id) {

                employees.remove(emp);

                repository.saveEmployees(employees);

                return true;
            }

        }

        return false;
    }


    public boolean updateEmployee(int id,
                                  String name,
                                  String department,
                                  double salary) {

        for (Employee emp : employees) {

            if (emp.getId() == id) {

                emp.setName(name);
                emp.setDepartment(department);
                emp.setSalary(salary);

                repository.saveEmployees(employees);

                return true;
            }

        }

        return false;
    }


    public Employee searchEmployee(int id) {

        for (Employee emp : employees) {

            if (emp.getId() == id) {

                return emp;

            }

        }

        return null;
    }


    public void viewEmployee() {

        if (employees.isEmpty()) {

            System.out.println("No Employees Found");

            return;
        }

        for (Employee emp : employees) {

            System.out.println(emp);

        }

    }

}