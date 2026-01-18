/**
 * Banking Teller Application that audits efficiency and accuracy of bank tellers
 * 
 * @author Mawande Madolo
 * @version 1.0
 */
public class Main {
    
    /**
     * Executes the banking teller audit simulation
     * 
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        try {
            // Customer data provided for the audit simulation
            String[] customerNames = {
                "Jennifer Figueroa",    // Position 1 - $100 deposit
                "Heather Mcgee",        // Position 2 - $100 deposit
                "Amanda Schwartz",      // Position 3 - $250 withdrawal
                "Nicole Yoder",         // Position 4 - $100 deposit
                "Melissa Hoffman",      // Position 5 - $475 deposit
                "Beatrice Helman",      // Position 6 - $250 withdrawal
                "Louis Sanders",        // Position 7 - $100 deposit
                "Catherine Altman",     // Position 8 - $100 deposit
                "Ralph Estees",         // Position 9 - $250 withdrawal
                "Samantha Augustine",   // Position 10 - $475 deposit
                "Peter Fredricks",      // Position 11 - $100 deposit
                "David Alters"          // Position 12 - $250 withdrawal
            };
            
            // Initialize and run the banking system
            BankingSystem bankingSystem = new BankingSystem();
            bankingSystem.addCustomersToQueue(customerNames);
            bankingSystem.processAllTransactions();
            bankingSystem.printResults();
            
        } catch (RuntimeException e) {
            System.err.println("Banking system error: " + e.getMessage());
            System.exit(1);
        } catch (Exception e) {
            System.err.println("Unexpected application error: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }
}