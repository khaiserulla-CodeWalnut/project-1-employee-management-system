package com.khaiserulla.ems.model;

public class Employee {
    private final int id;
    private String name;
    private String email;
    private Department department;
    private double salary;

    public Employee(int id, String name, String email, Department department, double salary) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.department = department;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    // Called automatically when an Employee is printed, e.g. System.out.println(employee).
    // Without this, Java prints the class name and a memory code (Employee@1b6d3586).
    // Fixed column widths keep printed employees lined up like a table.
    @Override
    public String toString() {
        return String.format("%-5d | %-15s | %-25s | %-10s | %,12.2f",
                id, name, email, department, salary);
    }
}