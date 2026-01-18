import java.io.*;
import java.util.*;

/**
 * Handles file operations for storing and retrieving employee data
 * 
 * @author Mawande Madolo
 * @version 1.0
 */
public class EmployeeProcessor {
    private static final String FILE_PATH = "src/employees.txt";
    
    /**
     * Saves employee records to a text file
     * 
     * @param employees list of employees to save
     */
    public void saveEmployees(List<Employee> employees) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_PATH))) {
            for (Employee emp : employees) {
                if (validateEmployee(emp)) {
                    writer.println("\"" + emp.getName() + "\", " + emp.getId() + ", " + (int)emp.getSalary());
                } else {
                    System.err.println("Invalid employee data, skipping: " + emp.toString());
                }
            }
        } catch (IOException e) {
            System.err.println("\nError saving employees: " + e.getMessage());
        }
    }
    
    /**
     * Loads employee records from a text file
     * 
     * @return list of employees loaded from file
     */
    public List<Employee> loadEmployees() {
        List<Employee> employees = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(", ");
                if (parts.length == 3) {
                    String name = parts[0].replace("\"", "");
                    int id = Integer.parseInt(parts[1]);
                    double salary = Double.parseDouble(parts[2]);
                    employees.add(new Employee(name, id, salary));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("\nError loading employees: " + e.getMessage());
        }
        return employees;
    }
    
    /**
     * Searches for an employee by ID
     * 
     * @param id the employee ID to search for
     * @return the employee if found, null otherwise
     */
    public Employee searchById(int id) {
        List<Employee> employees = loadEmployees();
        for (Employee emp : employees) {
            if (emp.getId() == id) {
                return emp;
            }
        }
        return null;
    }
    
    /**
     * Updates employee information by ID
     * 
     * @param id the employee ID to update
     * @param name the new name for the employee
     * @param salary the new salary for the employee
     */
    public void updateEmployee(int id, String name, double salary) {
        List<Employee> employees = loadEmployees();
        for (Employee emp : employees) {
            if (emp.getId() == id) {
                emp.setName(name);
                emp.setSalary(salary);
                break;
            }
        }
        saveEmployees(employees);
    }
    
    /**
     * Validates employee data before saving
     * 
     * @param emp the employee to validate
     * @return true if employee data is valid, false otherwise
     */
    private boolean validateEmployee(Employee emp) {
        return emp != null && emp.getName() != null && !emp.getName().trim().isEmpty() 
               && emp.getId() > 0 && emp.getSalary() >= 0;
    }
}