import java.util.List;

/**
 * Custom exception for minimum wage violations
 * 
 * @author Mawande Madolo
 * @version 1.0
 */
class MinimumWageException extends Exception {
    /**
     * Creates a new MinimumWageException with employee ID
     * 
     * @param employeeId the ID of the employee causing the violation
     */
    public MinimumWageException(int employeeId) {
        super("Employee " + employeeId + " salary cannot fall below minimum wage of $40,000");
    }
}

/**
 * Represents a manager who can give raises and demote employees
 * 
 * @author Mawande Madolo
 * @version 1.0
 */
public class Manager extends Employee {
    private static final double MINIMUM_WAGE = 40000.0;
    private EmployeeProcessor processor = new EmployeeProcessor();
    
    /**
     * Creates a new Manager with specified details
     * 
     * @param name the manager's name
     * @param id the manager's unique identifier
     * @param salary the manager's salary
     */
    public Manager(String name, int id, double salary) {
        super(name, id, salary);
    }
    
    /**
     * Gives a 10% raise to an employee
     * 
     * @param employee the employee to give a raise to
     */
    public void giveRaise(Employee employee) {
        double newSalary = employee.getSalary() * 1.10;
        employee.setSalary(newSalary);
        processor.updateEmployee(employee.getId(), employee.getName(), newSalary);
    }
    
    /**
     * Demotes an employee by reducing salary by 5%
     * 
     * @param employee the employee to demote
     * @throws MinimumWageException when salary would fall below minimum wage
     */
    public void demote(Employee employee) throws MinimumWageException {
        double newSalary = employee.getSalary() * 0.95;
        if (newSalary < MINIMUM_WAGE) {
            throw new MinimumWageException(employee.getId());
        }
        employee.setSalary(newSalary);
        processor.updateEmployee(employee.getId(), employee.getName(), newSalary);
    }
}