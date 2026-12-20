# Employee Management System

A console app to add, update, delete, search, filter and sort employees, and to calculate the average salary per department. Built in Core Java with no database; data is kept in memory while the app runs.

## Prerequisites
- JDK 21
- Maven 3.9+

## How to run
1. Clone the repo and open a terminal in the project folder
2. Run: `mvn compile exec:java "-Dexec.mainClass=com.khaiserulla.ems.Main"`
3. 6 sample employees load automatically. Choose an option from the menu.

## How to run tests
`mvn test`

## Project structure
| Folder | What it contains |
|---|---|
| `model` | `Employee`, `Department` |
| `repository` | `EmployeeRepository`: stores employees in an ArrayList |
| `service` | `EmployeeService` (features), `EmployeeValidator` (validation rules) |
| `ui` | `ConsoleMenu`: menu and user input |
| `exception` | `InvalidEmployeeException`, `EmployeeNotFoundException` |

## Features
1. Add employee
2. Update employee
3. Delete employee
4. Search by ID
5. Filter by department
6. Sort by salary
7. Average salary per department
8. Show all employees