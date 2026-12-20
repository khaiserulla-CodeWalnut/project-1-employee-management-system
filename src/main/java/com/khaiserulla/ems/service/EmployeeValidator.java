package com.khaiserulla.ems.service;

import com.khaiserulla.ems.exception.InvalidEmployeeException;
import com.khaiserulla.ems.model.Employee;

// Checks new employee data before it is saved.
// Used only by addEmployee and updateEmployee in EmployeeService.
// Throws InvalidEmployeeException if any rule fails.
public class EmployeeValidator {

    private static final double MAX_SALARY = 10_000_000;

    public void validate(Employee employee) {
        if (employee == null) {
            throw new InvalidEmployeeException("Employee details are required");
        }
        if (employee.getId() <= 0) {
            throw new InvalidEmployeeException("ID must be a positive number");
        }
        validateName(employee.getName());
        validateEmail(employee.getEmail());
        if (employee.getDepartment() == null) {
            throw new InvalidEmployeeException("Department is required");
        }
        validateSalary(employee.getSalary());
    }

    private void validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new InvalidEmployeeException("Name is required");
        }
        String trimmed = name.trim();
        if (trimmed.length() < 2 || trimmed.length() > 50) {
            throw new InvalidEmployeeException("Name must be 2 to 50 characters");
        }
        if (!trimmed.matches("[A-Za-z ]+")) {
            throw new InvalidEmployeeException("Name can contain only letters and spaces");
        }
    }

    private void validateEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new InvalidEmployeeException("Email is required");
        }
        int atPosition = email.indexOf('@');
        if (atPosition <= 0
                || email.indexOf('.', atPosition) < atPosition + 2
                || email.endsWith(".")) {
            throw new InvalidEmployeeException("Email is not valid");
        }
    }

    private void validateSalary(double salary) {
        if (salary <= 0 || salary > MAX_SALARY) {
            throw new InvalidEmployeeException(
                "Salary must be greater than 0 and at most 10,000,000");
        }
    }
}