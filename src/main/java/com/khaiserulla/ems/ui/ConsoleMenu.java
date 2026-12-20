package com.khaiserulla.ems.ui;

import com.khaiserulla.ems.exception.EmployeeNotFoundException;
import com.khaiserulla.ems.exception.InvalidEmployeeException;
import com.khaiserulla.ems.model.Department;
import com.khaiserulla.ems.model.Employee;
import com.khaiserulla.ems.service.EmployeeService;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class ConsoleMenu {

    private final EmployeeService service;
    private final Scanner scanner = new Scanner(System.in);

    public ConsoleMenu(EmployeeService service) {
        this.service = service;
    }

    public void start() {
        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> addEmployee();
                    case "2" -> updateEmployee();
                    case "3" -> deleteEmployee();
                    case "4" -> searchById();
                    case "5" -> filterByDepartment();
                    case "6" -> sortBySalary();
                    case "7" -> averageSalaryByDepartment();
                    case "8" -> printEmployees(service.getAllEmployees());
                    case "0" -> running = false;
                    default -> System.out.println("Invalid choice. Enter a number from the menu.");
                }
            } catch (InvalidEmployeeException | EmployeeNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        System.out.println("Goodbye!");
    }

    private void printMenu() {
        System.out.println();
        System.out.println("===== Employee Management System =====");
        System.out.println("1. Add employee");
        System.out.println("2. Update employee");
        System.out.println("3. Delete employee");
        System.out.println("4. Search by ID");
        System.out.println("5. Filter by department");
        System.out.println("6. Sort by salary");
        System.out.println("7. Average salary per department");
        System.out.println("8. Show all employees");
        System.out.println("0. Exit");
        System.out.print("Choose an option: ");
    }

    // ---------- Menu actions ----------

    private void addEmployee() {
        int id = readInt("ID: ");
        String name = readText("Name: ");
        String email = readText("Email: ");
        Department department = readDepartment();
        double salary = readDouble("Salary: ");

        service.addEmployee(new Employee(id, name, email, department, salary));
        System.out.println("Employee added.");
    }

    private void updateEmployee() {
        int id = readInt("ID of employee to update: ");
        System.out.println("Current: " + service.findById(id));

        String name = readText("New name: ");
        String email = readText("New email: ");
        Department department = readDepartment();
        double salary = readDouble("New salary: ");

        service.updateEmployee(new Employee(id, name, email, department, salary));
        System.out.println("Employee updated.");
    }

    private void deleteEmployee() {
        int id = readInt("ID of employee to delete: ");
        service.deleteEmployee(id);
        System.out.println("Employee deleted.");
    }

    private void searchById() {
        int id = readInt("ID to search: ");
        System.out.println(service.findById(id));
    }

    private void filterByDepartment() {
        Department department = readDepartment();
        printEmployees(service.findByDepartment(department));
    }

    private void sortBySalary() {
        String answer = readText("Ascending order? (y/n): ");
        boolean ascending = !answer.equalsIgnoreCase("n");
        printEmployees(service.sortBySalary(ascending));
    }

    private void averageSalaryByDepartment() {
        Map<Department, Double> averages = service.averageSalaryByDepartment();
        if (averages.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }
        for (Map.Entry<Department, Double> entry : averages.entrySet()) {
            System.out.printf("%-10s : %,.2f%n", entry.getKey(), entry.getValue());
        }
    }

    // ---------- Helpers for reading input and printing ----------

    private void printEmployees(List<Employee> employees) {
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }
        for (Employee employee : employees) {
            System.out.println(employee);
        }
    }

    private String readText(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private int readInt(String prompt) {
        while (true) {
            String input = readText(prompt);
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private double readDouble(String prompt) {
        while (true) {
            String input = readText(prompt);
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }

    private Department readDepartment() {
        String input = readText("Department " + Arrays.toString(Department.values()) + ": ");
        return Department.fromText(input);
    }
}