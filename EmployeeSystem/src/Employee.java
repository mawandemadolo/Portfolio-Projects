/**
 * Represents an employee with basic information including name, ID, and salary
 * 
 * @author Mawande Madolo
 * @version 1.0
 */
public class Employee {
    private String name;
    private int id;
    private double salary;
    
    /**
     * Creates a new Employee with specified details
     * 
     * @param name the employee's name
     * @param id the employee's unique identifier
     * @param salary the employee's salary
     */
    public Employee(String name, int id, double salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }
    
    // Getters and setters
    /**
     * Gets the employee's name
     * 
     * @return the employee's name
     */
    public String getName() { return name; }
    /**
     * Gets the employee's ID
     * 
     * @return the employee's unique identifier
     */
    public int getId() { return id; }
    /**
     * Gets the employee's salary
     * 
     * @return the employee's current salary
     */
    public double getSalary() { return salary; }
    
    /**
     * Sets the employee's name
     * 
     * @param name the new name for the employee
     */
    public void setName(String name) { this.name = name; }
    /**
     * Sets the employee's ID
     * 
     * @param id the new unique identifier for the employee
     */
    public void setId(int id) { this.id = id; }
    /**
     * Sets the employee's salary
     * 
     * @param salary the new salary for the employee
     */
    public void setSalary(double salary) { this.salary = salary; }
    
    /**
     * Returns a string representation of the employee
     * 
     * @return formatted string containing employee details
     */
    @Override
    public String toString() {
        return "Employee[id=" + id + ", name=" + name + ", salary=" + salary + "]";
    }
}
