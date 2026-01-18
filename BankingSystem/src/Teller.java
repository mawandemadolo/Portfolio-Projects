import java.util.ArrayList;
import java.util.List;

/**
 * Represents a bank teller with drawer balance and transaction processing capabilities
 * 
 * @author Mawande Madolo
 * @version 1.0
 */
public class Teller {
    /** Starting drawer balance for all tellers */
    private static final double STARTING_BALANCE = 2500.0;
    /** Minimum allowed drawer balance before warning */
    private static final double MIN_BALANCE_THRESHOLD = -5000.0;
    
    private int tellerNumber;
    private double drawerBalance;
    private List<Transaction> transactions;
    
    /**
     * Creates a new Teller with specified number and starting balance
     * 
     * @param tellerNumber the teller's identification number
     * @throws IllegalArgumentException when teller number is not positive
     */
    public Teller(int tellerNumber) throws IllegalArgumentException {
        try {
            if (tellerNumber <= 0) {
                throw new IllegalArgumentException("Teller number must be positive");
            }
            this.tellerNumber = tellerNumber;
            this.drawerBalance = STARTING_BALANCE;
            this.transactions = new ArrayList<>();
        } catch (IllegalArgumentException e) {
            System.err.println("Teller creation failed: " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Processes a transaction for the given customer based on their position in line
     * 
     * @param customer the customer to process
     */
    public void processTransaction(Customer customer) {
        try {
            if (customer == null) {
                throw new NullPointerException("Customer cannot be null");
            }
            
            int position = customer.getPositionInLine();
            String transactionType;
            double amount;
            
            // Apply business rules based on position
            if (position % 3 == 0) {
                transactionType = "Withdrawal";
                amount = 250.0;
                
                // Check if withdrawal would exceed minimum threshold
                if (drawerBalance - amount < MIN_BALANCE_THRESHOLD) {
                    throw new RuntimeException("Insufficient funds in drawer for withdrawal");
                }
                drawerBalance -= amount;
            } else if (position % 5 == 0) {
                transactionType = "Deposit";
                amount = 475.0;
                drawerBalance += amount;
            } else {
                transactionType = "Deposit";
                amount = 100.0;
                drawerBalance += amount;
            }
            
            // Create and store the transaction
            Transaction transaction = new Transaction(customer.getName(), transactionType, amount);
            transactions.add(transaction);
            
        } catch (NullPointerException e) {
            System.err.println("Transaction processing failed: " + e.getMessage());
        } catch (RuntimeException e) {
            System.err.println("Transaction error: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Unexpected error during transaction: " + e.getMessage());
        }
    }
    
    /**
     * Gets the teller's identification number
     * 
     * @return the teller number
     */
    public int getTellerNumber() {
        return tellerNumber;
    }
    
    /**
     * Gets the current drawer balance
     * 
     * @return the current drawer balance
     */
    public double getDrawerBalance() {
        return drawerBalance;
    }
    
    /**
     * Gets a copy of all transactions processed by this teller
     * 
     * @return a list of all transactions or empty list if error occurs
     */
    public List<Transaction> getTransactions() {
        try {
            return new ArrayList<>(transactions);
        } catch (Exception e) {
            System.err.println("Error retrieving transactions: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}