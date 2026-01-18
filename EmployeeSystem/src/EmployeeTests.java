import java.util.List;
import java.io.File;

/**
 * Comprehensive test suite for the Employee Management System
 * 
 * @author Mawande Madolo
 * @version 1.0
 */
public class EmployeeTests {
    private EmployeeProcessor processor = new EmployeeProcessor();
    private Manager manager = new Manager("Test Manager", 9000, 75000.0);
    
    /**
     * Main method to run all tests
     * 
     * @param args command line arguments
     */
    public static void main(String[] args) {
        EmployeeTests tests = new EmployeeTests();
        tests.runAllTests();
    }
    
    /**
     * Executes all test methods in sequence
     */
    public void runAllTests() {
        System.out.println("Running Employee Management System Tests...");
        testEmployeeCreation();
        testFileOperations();
        testSearchFunctionality();
        testManagerMethods();
        testErrorHandling();
        testUpdateOperations();
        System.out.println("All tests completed.");
    }
    
    /**
     * Tests employee creation and data validation
     */
    public void testEmployeeCreation() {
        System.out.println("\n--- Testing Employee Creation ---");
        Employee emp = new Employee("John Doe", 1001, 50000.0);
        System.out.println("Created: " + emp.toString());
        System.out.println("Name: " + emp.getName());
        System.out.println("ID: " + emp.getId());
        System.out.println("Salary: " + emp.getSalary());
        
        emp.setName("Jane Doe");
        emp.setSalary(55000.0);
        System.out.println("After update: " + emp.toString());
    }
    
    /**
     * Tests file creation, saving, and reading operations
     */
    public void testFileOperations() {
        System.out.println("\n--- Testing File Operations ---");
        List<Employee> testEmployees = List.of(
            new Employee("Alice", 2001, 45000.0),
            new Employee("Bob", 2002, 50000.0),
            new Employee("Charlie", 2003, 35000.0)
        );
        
        processor.saveEmployees(testEmployees);
        System.out.println("Saved " + testEmployees.size() + " employees to file");
        
        List<Employee> loadedEmployees = processor.loadEmployees();
        System.out.println("Loaded " + loadedEmployees.size() + " employees from file");
        
        for (Employee emp : loadedEmployees) {
            System.out.println("Loaded: " + emp.toString());
        }
    }
    
    /**
     * Tests employee search functionality by ID
     */
    public void testSearchFunctionality() {
        System.out.println("\n--- Testing Search Functionality ---");
        Employee found = processor.searchById(2001);
        if (found != null) {
            System.out.println("Found employee: " + found.toString());
        } else {
            System.out.println("Employee 2001 not found");
        }
        
        Employee notFound = processor.searchById(9999);
        if (notFound == null) {
            System.out.println("Employee 9999 correctly not found");
        }
    }
    
    /**
     * Tests manager methods including giving raises
     */
    public void testManagerMethods() {
        System.out.println("\n--- Testing Manager Methods ---");
        Employee testEmp = new Employee("Test Employee", 3001, 50000.0);
        System.out.println("Before raise: " + testEmp.getSalary());
        
        manager.giveRaise(testEmp);
        System.out.println("After 10% raise: " + testEmp.getSalary());
        
        System.out.println("Manager info: " + manager.toString());
    }
    
    /**
     * Tests error handling for minimum wage violations
     */
    public void testErrorHandling() {
        System.out.println("\n--- Testing Error Handling ---");
        Employee lowSalaryEmp = new Employee("Low Paid", 4001, 42000.0);
        
        try {
            manager.demote(lowSalaryEmp);
            System.out.println("Demoted successfully: " + lowSalaryEmp.getSalary());
        } catch (MinimumWageException e) {
            System.out.println("Caught expected exception: " + e.getMessage());
        }
        
        Employee veryLowSalaryEmp = new Employee("Very Low Paid", 4002, 41000.0);
        try {
            manager.demote(veryLowSalaryEmp);
            System.out.println("This should not print");
        } catch (MinimumWageException e) {
            System.out.println("Caught minimum wage violation: " + e.getMessage());
        }
    }
    
    /**
     * Tests employee update operations and persistence
     */
    public void testUpdateOperations() {
        System.out.println("\n--- Testing Update Operations ---");
        Employee updateEmp = new Employee("Update Test", 5001, 60000.0);
        List<Employee> employees = List.of(updateEmp);
        processor.saveEmployees(employees);
        
        System.out.println("Before update: " + updateEmp.toString());
        processor.updateEmployee(5001, "Updated Name", 65000.0);
        
        Employee updated = processor.searchById(5001);
        if (updated != null) {
            System.out.println("After update: " + updated.toString());
        }
    }
}
