package com.khaiserulla.ems.service;

import com.khaiserulla.ems.exception.EmployeeNotFoundException;
import com.khaiserulla.ems.exception.InvalidEmployeeException;
import com.khaiserulla.ems.model.Department;
import com.khaiserulla.ems.model.Employee;
import com.khaiserulla.ems.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;
import java.util.Map;

import static com.khaiserulla.ems.model.Department.*;
import static org.junit.jupiter.api.Assertions.*;

class EmployeeServiceTest {
    private final EmployeeService service =
            new EmployeeService(new EmployeeRepository(), new EmployeeValidator());

    private Employee employee(int id, String name, Department department, double salary) {
        return new Employee(id, name, "employee" + id + "@example.com", department, salary);
    }

    private void assertOriginalEmployee() {
        Employee saved = service.findById(1);
        assertAll(
                () -> assertEquals(1, service.getAllEmployees().size()),
                () -> assertEquals(1, saved.getId()),
                () -> assertEquals("Mira Rao", saved.getName()),
                () -> assertEquals("employee1@example.com", saved.getEmail()),
                () -> assertEquals(IT, saved.getDepartment()),
                () -> assertEquals(50_000, saved.getSalary()));
    }

    @Test
    void addAndFindPreservesAllFields() {
        service.addEmployee(employee(1, "Mira Rao", IT, 50_000));
        assertOriginalEmployee();
    }

    @Test
    void duplicateIdDoesNotReplaceOrAppend() {
        service.addEmployee(employee(1, "Mira Rao", IT, 50_000));
        assertThrows(InvalidEmployeeException.class,
                () -> service.addEmployee(employee(1, "Ali", SALES, 60_000)));
        assertOriginalEmployee();
    }

    private void assertRejected(Employee invalid) {
        assertThrows(InvalidEmployeeException.class, () -> service.addEmployee(invalid));
        assertTrue(service.getAllEmployees().isEmpty());
    }

    @Test
    void rejectsMissingEmployee() {
        assertRejected(null);
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1})
    void rejectsNonPositiveId(int id) {
        assertRejected(employee(id, "Mira", IT, 50_000));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   ", " A ", "Mira2", "Mary-Jane", "O'Brien"})
    void rejectsInvalidName(String name) {
        assertRejected(employee(1, name, IT, 50_000));
    }

    @Test
    void rejectsNameLongerThanFiftyCharacters() {
        assertRejected(employee(1, "A".repeat(51), IT, 50_000));
    }

    @ParameterizedTest
    @ValueSource(ints = {2, 50})
    void acceptsNameLengthBoundaries(int length) {
        String name = "A".repeat(length);
        service.addEmployee(employee(1, name, IT, 50_000));
        assertEquals(name, service.findById(1).getName());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "mira.example.com", "@example.com", "mira@host", "mira@.com", "mira@host."})
    void rejectsInvalidEmail(String email) {
        assertRejected(new Employee(1, "Mira", email, IT, 50_000));
    }

    @Test
    void rejectsMissingDepartment() {
        assertRejected(employee(1, "Mira", null, 50_000));
    }

    @ParameterizedTest
    @ValueSource(doubles = {-1, 0, 10_000_000.01, Double.POSITIVE_INFINITY})
    void rejectsOutOfRangeSalary(double salary) {
        assertRejected(employee(1, "Mira", IT, salary));
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.01, 10_000_000})
    void acceptsPositiveSalaryThroughMaximum(double salary) {
        service.addEmployee(employee(1, "Mira", IT, salary));
        assertEquals(salary, service.findById(1).getSalary());
    }

    @Test
    void updateChangesAllEditableFieldsForExistingId() {
        service.addEmployee(employee(1, "Mira Rao", IT, 50_000));
        service.updateEmployee(new Employee(1, "Ali", "ali@example.com", HR, 60_000));

        Employee saved = service.findById(1);
        assertAll(
                () -> assertEquals(1, service.getAllEmployees().size()),
                () -> assertEquals("Ali", saved.getName()),
                () -> assertEquals("ali@example.com", saved.getEmail()),
                () -> assertEquals(HR, saved.getDepartment()),
                () -> assertEquals(60_000, saved.getSalary()));
    }

    @Test
    void invalidSalaryLeavesEveryOriginalFieldUnchanged() {
        service.addEmployee(employee(1, "Mira Rao", IT, 50_000));
        Employee invalid = new Employee(1, "Ali", "ali@example.com", HR, -1);
        assertThrows(InvalidEmployeeException.class, () -> service.updateEmployee(invalid));
        assertOriginalEmployee();
    }

    @Test
    void updateMissingIdDoesNotInsert() {
        assertThrows(EmployeeNotFoundException.class,
                () -> service.updateEmployee(employee(8, "Mira", HR, 40_000)));
        assertTrue(service.getAllEmployees().isEmpty());
    }

    @Test
    void deleteRemovesOnlyRequestedEmployeeAndSearchReportsMissingId() {
        service.addEmployee(employee(1, "Mira Rao", IT, 50_000));
        service.addEmployee(employee(2, "Ali", HR, 60_000));
        service.deleteEmployee(2);
        assertThrows(EmployeeNotFoundException.class, () -> service.findById(2));
        assertOriginalEmployee();
    }

    @Test
    void deleteMissingIdLeavesExistingEmployeesUntouched() {
        service.addEmployee(employee(1, "Mira Rao", IT, 50_000));
        assertThrows(EmployeeNotFoundException.class, () -> service.deleteEmployee(99));
        assertOriginalEmployee();
    }

    private void addSampleEmployees() {
        service.addEmployee(employee(1, "Zara", IT, 60_000));
        service.addEmployee(employee(2, "Mira", HR, 40_000));
        service.addEmployee(employee(3, "Ali", SALES, 60_000));
        service.addEmployee(employee(4, "Ravi", IT, 70_000.50));
    }

    private List<Integer> ids(List<Employee> employees) {
        return employees.stream().map(Employee::getId).toList();
    }

    @Test
    void departmentFilterReturnsOnlyMatches() {
        addSampleEmployees();
        assertEquals(List.of(1, 4), ids(service.findByDepartment(IT)));
        assertTrue(service.findByDepartment(FINANCE).isEmpty());
    }

    @Test
    void bothSalaryDirectionsBreakTiesByNameWithoutReorderingStoredRecords() {
        addSampleEmployees();
        assertEquals(List.of(2, 3, 1, 4), ids(service.sortBySalary(true)));
        assertEquals(List.of(4, 3, 1, 2), ids(service.sortBySalary(false)));
        assertEquals(List.of(1, 2, 3, 4), ids(service.getAllEmployees()));
    }

    @Test
    void averagesIncludeOnlyPopulatedDepartmentsAndPreserveFractions() {
        addSampleEmployees();
        assertEquals(Map.of(IT, 65_000.25, HR, 40_000.0, SALES, 60_000.0),
                service.averageSalaryByDepartment());
    }

    @Test
    void emptyDirectoryHasNoDepartmentAverages() {
        assertTrue(service.averageSalaryByDepartment().isEmpty());
    }
}
