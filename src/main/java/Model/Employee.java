package Model;

import java.io.Serializable;
import java.lang.String;

public class Employee implements Serializable {
    private int id;
    private String name;
    private String department;
    private double salary;

    //default constructor
    public Employee(){

    }
    //constructor
    public Employee(int id, String name,String department, double salary) {
        this.id = id;
        this.name = name;
        this.department=department;
        this.salary = salary;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    // Setters
    public void setName(String newName) {
        this.name = newName;
    }

    public void setSalary(double newSalary) {
        this.salary = newSalary;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}


