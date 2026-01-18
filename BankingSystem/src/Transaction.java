/**
 * Represents a banking transaction with customer information, type, and amount
 * 
 * @author Mawande Madolo
 * @version 1.0
 */
public class Transaction {
    private String customerName;
    private String type;
    private double amount;
    
    /**
     * Creates a new Transaction with validation
     * 
     * @param customerName the name of the customer
     * @param type the transaction type
     * @param amount the transaction amount
     * @throws IllegalArgumentException when any parameter is invalid
     */
    public Transaction(String customerName, String type, double amount) throws IllegalArgumentException {
        try {
            if (customerName == null || customerName.trim().isEmpty()) {
                throw new IllegalArgumentException("Customer name cannot be null or empty");
            }
            if (type == null || type.trim().isEmpty()) {
                throw new IllegalArgumentException("Transaction type cannot be null or empty");
            }
            if (amount < 0) {
                throw new IllegalArgumentException("Transaction amount cannot be negative");
            }
            
            this.customerName = customerName;
            this.type = type;
            this.amount = amount;
        } catch (IllegalArgumentException e) {
            System.err.println("Transaction creation failed: " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Gets the customer name for this transaction
     * 
     * @return the customer name
     */
    public String getCustomerName() {
        return customerName;
    }
    
    /**
     * Gets the transaction type
     * 
     * @return the transaction type
     */
    public String getType() {
        return type;
    }
    
    /**
     * Gets the transaction amount
     * 
     * @return the transaction amount
     */
    public double getAmount() {
        return amount;
    }
    
    /**
     * Returns a formatted string representation of the transaction
     * 
     * @return formatted transaction string or "Invalid Transaction" if error occurs
     */
    @Override
    public String toString() {
        try {
            return String.format("%s - %s $%.2f", customerName, type, amount);
        } catch (Exception e) {
            return "Invalid Transaction";
        }
    }
}