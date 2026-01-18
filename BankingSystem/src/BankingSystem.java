import java.util.ArrayList;
import java.util.List;

/**
 * Main banking system that manages customer queue and teller operations
 * 
 * @author Mawande Madolo
 * @version 1.0
 */
public class BankingSystem {
    private List<Customer> customerQueue;
    private Teller teller1;
    private Teller teller2;
    
    /**
     * Initializes the banking system with two tellers and an empty customer queue
     * 
     * @throws RuntimeException when teller initialization fails
     */
    public BankingSystem() {
        try {
            this.customerQueue = new ArrayList<>();
            this.teller1 = new Teller(1);
            this.teller2 = new Teller(2);
        } catch (IllegalArgumentException e) {
            System.err.println("Banking system initialization failed: " + e.getMessage());
            throw new RuntimeException("Cannot initialize banking system", e);
        }
    }
    
    /**
     * Adds customers to the queue from an array of names
     * 
     * @param customerNames array of customer names
     */
    public void addCustomersToQueue(String[] customerNames) {
        try {
            if (customerNames == null) {
                throw new NullPointerException("Customer names array cannot be null");
            }
            
            // Process each customer name and create Customer objects
            for (int i = 0; i < customerNames.length; i++) {
                try {
                    Customer customer = new Customer(customerNames[i], i + 1);
                    customerQueue.add(customer);
                } catch (IllegalArgumentException e) {
                    System.err.println("Skipping invalid customer at position " + (i + 1) + ": " + e.getMessage());
                }
            }
        } catch (NullPointerException e) {
            System.err.println("Error adding customers: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Unexpected error while adding customers: " + e.getMessage());
        }
    }
    
    /**
     * Processes all transactions for customers in the queue
     */
    public void processAllTransactions() {
        try {
            if (customerQueue.isEmpty()) {
                throw new RuntimeException("No customers in queue to process");
            }
            
            // Process each customer, alternating between tellers
            for (int i = 0; i < customerQueue.size(); i++) {
                try {
                    Customer customer = customerQueue.get(i);
                    
                    // Alternate customers between tellers based on array index
                    if (i % 2 == 0) {
                        teller1.processTransaction(customer);
                    } else {
                        teller2.processTransaction(customer);
                    }
                } catch (IndexOutOfBoundsException e) {
                    System.err.println("Error accessing customer at index " + i + ": " + e.getMessage());
                } catch (Exception e) {
                    System.err.println("Error processing customer " + (i + 1) + ": " + e.getMessage());
                }
            }
        } catch (RuntimeException e) {
            System.err.println("Transaction processing error: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Unexpected error during transaction processing: " + e.getMessage());
        }
    }
    
    /**
     * Prints a comprehensive audit report showing all transactions and final balances
     */
    public void printResults() {
        try {
            System.out.println("\n\n=== BANKING TELLER AUDIT REPORT ===\n");
            
            // Report for Teller 1
            System.out.println("TELLER 1 CUSTOMERS:");
            List<Transaction> teller1Transactions = teller1.getTransactions();
            for (Transaction transaction : teller1Transactions) {
                System.out.println("  " + transaction);
            }
            System.out.printf("Final Drawer Balance: $%.2f%n%n", teller1.getDrawerBalance());
            
            // Report for Teller 2
            System.out.println("TELLER 2 CUSTOMERS:");
            List<Transaction> teller2Transactions = teller2.getTransactions();
            for (Transaction transaction : teller2Transactions) {
                System.out.println("  " + transaction);
            }
            System.out.printf("Final Drawer Balance: $%.2f%n", teller2.getDrawerBalance());
            
        } catch (NullPointerException e) {
            System.err.println("Error printing results - teller data unavailable: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Unexpected error while printing results: " + e.getMessage());
        }
    }
}