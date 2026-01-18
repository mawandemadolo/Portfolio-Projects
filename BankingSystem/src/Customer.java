/**
 * Represents a bank customer with name and position in queue
 * 
 * @author Mawande Madolo
 * @version 1.0
 */
public class Customer {
    private String name;
    private int positionInLine;
    
    /**
     * Creates a new Customer with validation
     * 
     * @param name the customer's full name
     * @param positionInLine the customer's position in queue
     * @throws IllegalArgumentException when name is null/empty or position is not positive
     */
    public Customer(String name, int positionInLine) throws IllegalArgumentException {
        try {
            if (name == null || name.trim().isEmpty()) {
                throw new IllegalArgumentException("Customer name cannot be null or empty");
            }
            if (positionInLine <= 0) {
                throw new IllegalArgumentException("Position in line must be positive");
            }
            
            this.name = name.trim();
            this.positionInLine = positionInLine;
        } catch (IllegalArgumentException e) {
            System.err.println("Customer creation failed: " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Gets the customer's name
     * 
     * @return the customer's name or "Unknown Customer" if error occurs
     */
    public String getName() {
        try {
            return name;
        } catch (Exception e) {
            System.err.println("Error retrieving customer name: " + e.getMessage());
            return "Unknown Customer";
        }
    }
    
    /**
     * Gets the customer's position in line
     * 
     * @return the position in line or 1 if error occurs
     */
    public int getPositionInLine() {
        try {
            return positionInLine;
        } catch (Exception e) {
            System.err.println("Error retrieving position: " + e.getMessage());
            return 1;
        }
    }
}