import java.util.List;

/**
 * Demonstrates all functionality of the Employee Management System
 * Creates sample employees from data file
 * Create an employee with values you define (any values you wish)
 * Give employee 1002 and 1006 a raise
 * Demote employee 1004
 * Saves them to the same file
 * Print the properties of the manager to the screen
 * Shows proper error handling
 * 
 * @author Mawande Madolo
 * @version 1.0
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Employee Management System Demo ===");
        
        EmployeeProcessor processor = new EmployeeProcessor();
        Manager manager = new Manager("John Smith", 9999, 80000.0);
        
        // 1. Load employees from data file
        System.out.println("\n1. Loading employees from data file...");
        List<Employee> employees = processor.loadEmployees();
        System.out.println("Loaded " + employees.size() + " employees");
        
        // 2. Create new employee with custom values
        System.out.println("\n2. Creating new employee...");
        Employee newEmployee = new Employee("Michael Rodriguez", 1010, 62000.0);
        employees.add(newEmployee);
        processor.saveEmployees(employees);
        System.out.println("Created: " + newEmployee.toString());
        
        // 3. Give raises to employees 1002 and 1006
        System.out.println("\n3. Giving raises to employees 1002 and 1006...");
        Employee emp1002 = processor.searchById(1002);
        Employee emp1006 = processor.searchById(1006);
        
        if (emp1002 != null) {
            System.out.println("Before raise - " + emp1002.toString());
            manager.giveRaise(emp1002);
            System.out.println("After raise - " + emp1002.toString());
        }
        
        if (emp1006 != null) {
            System.out.println("Before raise - " + emp1006.toString());
            manager.giveRaise(emp1006);
            System.out.println("After raise - " + emp1006.toString());
        }
        
        // 4. Demote employee 1004 with error handling
        System.out.println("\n4. Attempting to demote employee 1004...");
        Employee emp1004 = processor.searchById(1004);
        if (emp1004 != null) {
            System.out.println("Before demotion - " + emp1004.toString());
            if (emp1004.getSalary() < 40000.0) {
                System.out.println("Salary is already below minimum wage of $40,000");
            }
            try {
                manager.demote(emp1004);
                System.out.println("After demotion - " + emp1004.toString());
            } catch (MinimumWageException e) {
                System.err.println("ERROR: " + e.getMessage());
            }
        }
        
        // 5. All changes have been automatically saved by Manager methods
        System.out.println("\n5. All salary changes saved to file automatically");
        
        // 6. Print manager properties
        System.out.println("\n6. Manager Properties:");
        System.out.println(manager.toString());
        
        // 7. Display all final employees
        System.out.println("\n7. Final Employee List:");
        employees = processor.loadEmployees();
        for (Employee emp : employees) {
            System.out.println(emp.toString());
        }
        
        System.out.println("\n=== Demo Complete ===");
    }
}