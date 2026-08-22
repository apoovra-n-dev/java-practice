package Utility;

public class Validation {

    // Validate Employee Name
    public static boolean isValidName(String name) {

        if (name == null) {
            return false;
        }

        name = name.trim();

        return name.matches("^[A-Za-z]+( [A-Za-z]+)*$");
    }

    // Validate Department
    public static boolean isValidDepartment(String department) {

        if (department == null) {
            return false;
        }

        department = department.trim();

        return department.matches("^[A-Za-z]+( [A-Za-z]+)*$");
    }

    // Validate Salary
    public static boolean isValidSalary(double salary) {

        return salary > 0;
    }

}