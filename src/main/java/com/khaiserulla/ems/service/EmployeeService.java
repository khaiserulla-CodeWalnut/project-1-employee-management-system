package com.khaiserulla.ems.service;

import com.khaiserulla.ems.exception.EmployeeNotFoundException;
import com.khaiserulla.ems.exception.InvalidEmployeeException;
import com.khaiserulla.ems.model.Department;
import com.khaiserulla.ems.model.Employee;
import com.khaiserulla.ems.repository.EmployeeRepository;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class EmployeeService {

    private final EmployeeRepository repository;
    private final EmployeeValidator validator;

    public EmployeeService(EmployeeRepository repository, EmployeeValidator validator) {
        this.repository = repository;
        this.validator = validator;
    }

    // ---------- Add / Update / Delete / Search ----------

    // Validates first, then checks for duplicate ID, then saves.
    // Invalid data never reaches the repository.
    public void addEmployee(Employee employee) {
        validator.validate(employee);
        if (repository.existsById(employee.getId())) {
            throw new InvalidEmployeeException(
                "Employee with ID " + employee.getId() + " already exists");
        }
        repository.save(employee);
    }

    // Validates the new data before changing anything,
    // so the original employee stays unchanged if the data is invalid.
    public void updateEmployee(Employee updated) {
        validator.validate(updated);
        Employee existing = findById(updated.getId());
        existing.setName(updated.getName());
        existing.setEmail(updated.getEmail());
        existing.setDepartment(updated.getDepartment());
        existing.setSalary(updated.getSalary());
    }

    public void deleteEmployee(int id) {
        boolean deleted = repository.deleteById(id);
        if (!deleted) {
            throw new EmployeeNotFoundException("No employee found with ID " + id);
        }
    }

    // Read-only, so no validation needed.
    // Repository returns an empty Optional if the ID doesn't exist;
    // orElseThrow turns that into EmployeeNotFoundException.
    public Employee findById(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("No employee found with ID " + id));
    }

    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    // ---------- Filter / Sort / Average ----------

    public List<Employee> findByDepartment(Department department) {
        return repository.findAll().stream()
                .filter(employee -> employee.getDepartment() == department)
                .toList();
    }

    public List<Employee> sortBySalary(boolean ascending) {
        Comparator<Employee> bySalary = Comparator.comparingDouble(Employee::getSalary);
        if (!ascending) {
            bySalary = bySalary.reversed();
        }
        Comparator<Employee> bySalaryThenName = bySalary.thenComparing(Employee::getName);

        return repository.findAll().stream()
                .sorted(bySalaryThenName)
                .toList();
    }

    public Map<Department, Double> averageSalaryByDepartment() {
        return repository.findAll().stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        TreeMap::new,
                        Collectors.averagingDouble(Employee::getSalary)));
    }
}