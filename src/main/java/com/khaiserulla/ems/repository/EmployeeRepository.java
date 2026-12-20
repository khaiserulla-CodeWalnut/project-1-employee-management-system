package com.khaiserulla.ems.repository;

import com.khaiserulla.ems.model.Employee;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EmployeeRepository {

    private final List<Employee> employees = new ArrayList<>();

    public void save(Employee employee) {
        employees.add(employee);
    }

    public Optional<Employee> findById(int id) {
        for (Employee employee : employees) {
            if (employee.getId() == id) {
                return Optional.of(employee);
            }
        }
        return Optional.empty();
    }

    public boolean existsById(int id) {
        return findById(id).isPresent();
    }

    public List<Employee> findAll() {
        return new ArrayList<>(employees);
    }

    public boolean deleteById(int id) {
        return employees.removeIf(employee -> employee.getId() == id);
    }
}