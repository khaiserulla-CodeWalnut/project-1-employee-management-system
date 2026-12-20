# Handover – Project 1: Employee Management System

**Built by:** Khaiser · **Handed over to:** Asif · **Date:** 21 Dec

## What it does
Console app to add, update, delete, search, filter, sort employees and calculate the average salary per department. Data is kept in memory only.

## How to run
1. JDK 21 and Maven installed
2. `mvn compile exec:java "-Dexec.mainClass=com.khaiserulla.ems.Main"`
3. 6 sample employees load at startup

## Structure
| Package | Class | Job |
|---|---|---|
| model | Employee, Department | Data |
| repository | EmployeeRepository | Stores employees in an ArrayList |
| service | EmployeeValidator | Validation rules |
| service | EmployeeService | All features – **test this class** |
| ui | ConsoleMenu | Menu and input only |
| exception | InvalidEmployeeException, EmployeeNotFoundException | Errors |

## Validation rules
- ID: positive and unique
- Name: 2–50 characters, letters and spaces only
- Email: something before @, a dot after it, can't end with a dot
- Department: IT, HR, FINANCE, SALES, OPERATIONS (any case)
- Salary: greater than 0, at most 10,000,000

## What to test (EmployeeService)
- Add: valid employee saved; duplicate ID rejected; each invalid field rejected
- Update: works for existing ID; missing ID throws; invalid data leaves the original unchanged
- Delete: works for existing ID; missing ID throws
- Search: found; not found throws
- Filter: correct employees; empty department returns empty list
- Sort: ascending and descending; same salary sorted by name
- Average: correct per department; no employees returns empty result

Tests go in `src/test/java/com/khaiserulla/ems/service/`.

## Known limitations
- Data is lost when the app closes (no database)
- Salary uses `double` – real money apps use `BigDecimal`
- Email check is basic
- Names with hyphens or apostrophes (e.g. O'Brien) are rejected