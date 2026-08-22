package Main;

import Model.Employee;
import Service.EmployeeOperations;
import Service.EmployeeService;
import Utility.Validation;

import java.util.Scanner;

public class EmployeeManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EmployeeOperations service = new EmployeeService();

        while (true) {

            System.out.println("\n====== Employee Management System ======");
            System.out.println("1. Add Employee");
            System.out.println("2. Delete Employee");
            System.out.println("3. Update Employee");
            System.out.println("4. Search Employee");
            System.out.println("5. View Employees");
            System.out.println("6. Exit");
            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    int id;

                    while (true) {

                        System.out.print("Enter Employee ID : ");
                        id = sc.nextInt();

                        if (id <= 0) {
                            System.out.println("Invalid ID. Please enter a positive ID.");
                            continue;
                        }

                        if (service.isEmployeeIdExists(id)) {
                            System.out.println("Employee ID already exists.");
                            continue;
                        }

                        break;
                    }

                    sc.nextLine();

                    String name;

                    while (true) {

                        System.out.print("Enter Employee Name : ");
                        name = sc.nextLine();

                        if (Validation.isValidName(name)) {
                            break;
                        }

                        System.out.println("Invalid Name.");
                    }

                    String department;

                    while (true) {

                        System.out.print("Enter Department : ");
                        department = sc.nextLine();

                        if (Validation.isValidDepartment(department)) {
                            break;
                        }

                        System.out.println("Invalid Department.");
                    }

                    double salary;

                    while (true) {

                        System.out.print("Enter Salary : ");
                        salary = sc.nextDouble();

                        if (Validation.isValidSalary(salary)) {
                            break;
                        }

                        System.out.println("Invalid Salary.");
                    }

                    Employee employee = new Employee(id, name, department, salary);

                    if (service.addEmployee(employee)) {
                        System.out.println("Employee Added Successfully");
                    } else {
                        System.out.println("Employee Not Added");
                    }

                    break;

                case 2:

                    int Id;

                    System.out.print("Enter Employee ID : ");

                    int deleteId = sc.nextInt();

                    if (service.deleteEmployee(deleteId)) {

                        System.out.println("Employee Deleted Successfully");
                    }
                    else {

                        System.out.println("Employee Not Found");
                    }

                    break;

                case 3:

                    System.out.print("Enter Employee ID : ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Name : ");
                    String newName = sc.nextLine();

                    System.out.print("Enter New Department : ");
                    String newDepartment = sc.nextLine();

                    System.out.print("Enter New Salary : ");
                    double newSalary = sc.nextDouble();

                    if (service.updateEmployee(updateId,
                            newName,
                            newDepartment,
                            newSalary)) {

                        System.out.println("Employee Updated Successfully");
                    }
                    else {

                        System.out.println("Employee Not Found");
                    }

                    break;

                case 4:

                    System.out.print("Enter Employee ID : ");

                    int searchId = sc.nextInt();

                    Employee emp = service.searchEmployee(searchId);

                    if (emp != null) {

                        System.out.println(emp);
                    }
                    else {

                        System.out.println("Employee Not Found");
                    }

                    break;

                case 5:

                    service.viewEmployee();

                    break;

                case 6:

                    System.out.println("Thank You...");

                    System.exit(0);

                default:

                    System.out.println("Invalid Choice");
            }

        }

    }
}