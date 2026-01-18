# Employee Management System

A comprehensive employee management system demonstrating inheritance, custom exceptions, and file persistence in Java.

## Overview

This application manages employee data with support for different employee types, salary management, and persistent data storage. It showcases advanced object-oriented programming concepts including inheritance hierarchies and custom exception handling.

## Features

- **Inheritance Hierarchy**: Employee base class with Manager specialization
- **Custom Exception Handling**: MinimumWageException for salary validation
- **File Persistence**: Employee data serialization and deserialization
- **Salary Management**: Raise and demotion functionality with business rules
- **Data Validation**: Comprehensive input validation and error handling
- **Professional Documentation**: Complete JavaDoc documentation

## Architecture

### Core Classes

- **`Employee`**: Base class with name, ID, and salary management
- **`Manager`**: Extends Employee with additional management capabilities
- **`EmployeeProcessor`**: Handles file I/O and data persistence operations
- **`MinimumWageException`**: Custom exception for wage policy violations

### Design Patterns

- **Inheritance**: Manager inherits from Employee with specialized behavior
- **Exception Handling**: Custom exceptions for business rule enforcement
- **File Persistence**: Serialization for data storage and retrieval

## Key Functionality

### Employee Operations
- Create and manage employee records
- Update employee information
- Salary management with validation

### Manager Operations
- Give 10% raises to employees
- Demote employees with salary reduction
- Enforce minimum wage policies ($40,000)

### Data Persistence
- Save employee data to files
- Load employee data from storage
- Handle file I/O exceptions gracefully

## Usage

```bash
javac *.java
java Main
```

## Sample Operations

```java
// Create employees
Employee emp1 = new Employee("John Doe", 101, 45000);
Manager mgr1 = new Manager("Jane Smith", 201, 75000);

// Manager gives raise
mgr1.giveRaise(emp1); // 10% increase

// Manager demotes employee
mgr1.demoteEmployee(emp1); // Salary reduction with minimum wage check
```

## Exception Handling

### MinimumWageException
Thrown when operations would result in salary below $40,000:
```java
public class MinimumWageException extends Exception {
    public MinimumWageException(int employeeId) {
        super("Employee " + employeeId + " salary cannot fall below minimum wage of $40,000");
    }
}
```

### File I/O Exceptions
- **IOException**: File read/write operations
- **ClassNotFoundException**: Deserialization errors
- **SecurityException**: File access permissions

## Technical Features

### Object-Oriented Design
- **Encapsulation**: Private fields with public accessors
- **Inheritance**: Manager extends Employee functionality
- **Polymorphism**: Manager can be treated as Employee

### File Operations
- **Serialization**: Object persistence to disk
- **Deserialization**: Object restoration from files
- **Exception Recovery**: Graceful handling of file errors

### Business Logic
- **Salary Validation**: Minimum wage enforcement
- **Percentage Calculations**: Accurate raise computations
- **Data Integrity**: Consistent employee record management

## Class Hierarchy

```
Employee
├── name: String
├── id: int
├── salary: double
└── methods: getName(), getId(), getSalary(), setSalary()

Manager extends Employee
├── MINIMUM_WAGE: double (40000.0)
├── processor: EmployeeProcessor
└── methods: giveRaise(), demoteEmployee()
```

## Skills Demonstrated

- **Inheritance**: Proper use of extends keyword and super calls
- **Custom Exceptions**: Creating and throwing business-specific exceptions
- **File I/O**: Serialization and deserialization of objects
- **Encapsulation**: Proper data hiding and accessor methods
- **Business Logic**: Real-world employee management scenarios
- **Error Handling**: Comprehensive exception management
- **Documentation**: Professional JavaDoc standards

## Files Generated

- `employees.dat` - Serialized employee data
- `employee_log.txt` - Transaction log file

## Author

**Mawande Madolo** - Version 1.0

---

*This project demonstrates advanced Java OOP concepts and enterprise-level employee management functionality.*