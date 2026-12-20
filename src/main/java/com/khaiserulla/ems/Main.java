package com.khaiserulla.ems;

import com.khaiserulla.ems.model.Department;
import com.khaiserulla.ems.model.Employee;
import com.khaiserulla.ems.repository.EmployeeRepository;
import com.khaiserulla.ems.service.EmployeeService;
import com.khaiserulla.ems.service.EmployeeValidator;
import com.khaiserulla.ems.ui.ConsoleMenu;

public class Main {

    public static void main(String[] args) {
        EmployeeRepository repository = new EmployeeRepository();
        EmployeeValidator validator = new EmployeeValidator();
        EmployeeService service = new EmployeeService(repository, validator);

        loadSampleData(service);

        ConsoleMenu menu = new ConsoleMenu(service);
        menu.start();
    }

    private static void loadSampleData(EmployeeService service) {
        service.addEmployee(new Employee(101, "Khaiser", "khaiser@example.com", Department.IT, 85000));
        service.addEmployee(new Employee(102, "Asif", "asif@example.com", Department.IT, 90000));
        service.addEmployee(new Employee(103, "Priya", "priya@example.com", Department.HR, 60000));
        service.addEmployee(new Employee(104, "Rahul", "rahul@example.com", Department.FINANCE, 75000));
        service.addEmployee(new Employee(105, "Sneha", "sneha@example.com", Department.HR, 60000));
        service.addEmployee(new Employee(106, "Arjun", "arjun@example.com", Department.SALES, 55000));
    }
}