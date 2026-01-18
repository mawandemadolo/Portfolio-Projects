package org.example;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
  * Main application class for the Rewards Points Calculator that processes customer data, handles transactions, and generates reports
  * 
  * @author Mawande Madolo
  * @version 1.0
  */
public class Main {
    private static final String CUSTOMER_INPUT_FILE = "input.csv";
    private static final String REWARDS_REPORT_FILE = "report.txt";
    private static final int EXIT_FLEET_NUMBER = 0;

    /**
      * Main entry point for the application
      * 
      * @param args Command line arguments
      */
    public static void main(String[] args) {
        try {
            runRewardsCalculator();
        } catch (IOException e) {
            handleFileError(e);
        }
    }

    /**
      * Orchestrates the complete rewards calculator workflow
      * 
      * @throws IOException if file operations fail
      */
    private static void runRewardsCalculator() throws IOException {
        try (Scanner userInput = new Scanner(System.in)) {
            String userName = promptForUserName(userInput);
            
            List<Customer> customerList = loadCustomers();
            Map<Integer, Customer> fleetToCustomerMap = buildCustomerLookup(customerList);
            
            displayWelcomeMessage(userName, customerList.size());
            captureTransactions(fleetToCustomerMap, userInput);
            generateReport(customerList);
        }
    }

    /**
      * Loads customer data from the CSV input file
      * 
      * @returns list of customers read from file
      * @throws IOException if file reading fails
      */
    private static List<Customer> loadCustomers() throws IOException {
        return FileManager.readCustomersFromCSV(CUSTOMER_INPUT_FILE);
    }

    /**
      * Displays welcome message with loaded customer count
      * 
      * @param customerCount number of customers loaded from file
      */
    private static void displayWelcomeMessage(String userName, int customerCount) {
        System.out.println("Rewards Points Calculator");
        System.out.println("Welcome, " + userName + "!");
        System.out.println("Loaded " + customerCount + " customers from " + CUSTOMER_INPUT_FILE);
    }

    /**
      * Generates and saves the final rewards report to file
      * 
      * @param customerList list of customers to include in report
      * @throws IOException if file writing fails
      */
    private static void generateReport(List<Customer> customerList) throws IOException {
        FileManager.writeReport(customerList, REWARDS_REPORT_FILE);
        System.out.println("\nReport generated: " + REWARDS_REPORT_FILE);
    }

    /**
      * Handles and displays file processing errors
      * 
      * @param error the IOException that occurred during file operations
      */
    private static void handleFileError(IOException error) {
        System.err.println("Error processing files: " + error.getMessage());
    }

    /**
      * Creates a lookup map for fast customer retrieval by fleet number
      * 
      * @param customerList list of customers to map
      * @returns map with fleet number as key and Customer as value
      */
    private static Map<Integer, Customer> buildCustomerLookup(List<Customer> customerList) {
        Map<Integer, Customer> fleetToCustomerMap = new HashMap<>();
        for (Customer customer : customerList) {
            fleetToCustomerMap.put(customer.getFleetNumber(), customer);
        }
        return fleetToCustomerMap;
    }

    /**
      * Handles interactive transaction capture from user input
      * 
      * @param fleetToCustomerMap lookup map of fleet numbers to customers
      */
    private static void captureTransactions(Map<Integer, Customer> fleetToCustomerMap, Scanner userInput) {
        displayTransactionInstructions();

            while (true) {
                int fleetNumber = promptForFleetNumber(userInput);
                
                if (isExitRequested(fleetNumber)) {
                    break;
                }

                Customer customer = findCustomer(fleetToCustomerMap, fleetNumber);
                if (customer == null) {
                    displayFleetNotFoundError(fleetNumber);
                    continue;
                }

                double gallonsPurchased = promptForGallons(userInput);
                if (isInvalidGallons(gallonsPurchased)) {
                    displayInvalidGallonsError();
                    continue;
                }

                processTransaction(customer, gallonsPurchased, fleetNumber);
            }
    }

    /**
      * Displays instructions for transaction input process
      */
    private static void displayTransactionInstructions() {
        System.out.println("\nCapture transactions (fleet number and gallons). Enter 0 for fleet number to finish and write output.");
    }

    /**
      * Prompts user to enter a fleet number
      * 
      * @param userInput scanner for reading user input
      * @returns fleet number entered by user
      */
    private static int promptForFleetNumber(Scanner userInput) {
        System.out.print("\nFleet Number: ");
        return userInput.nextInt();
    }

    /**
      * Checks if user requested to exit transaction loop
      * 
      * @param fleetNumber fleet number entered by user
      * @returns true if user wants to exit (entered 0)
      */
    private static boolean isExitRequested(int fleetNumber) {
        return fleetNumber == EXIT_FLEET_NUMBER;
    }

    /**
      * Finds customer by fleet number in the lookup map
      * 
      * @param fleetToCustomerMap customer lookup map
      * @param fleetNumber fleet number to search for
      * @returns customer if found, null otherwise
      */
    private static Customer findCustomer(Map<Integer, Customer> fleetToCustomerMap, int fleetNumber) {
        return fleetToCustomerMap.get(fleetNumber);
    }

    /**
      * Displays error message when fleet number is not found
      * 
      * @param fleetNumber the invalid fleet number entered
      */
    private static void displayFleetNotFoundError(int fleetNumber) {
        System.out.println("Fleet number " + fleetNumber + " not found. Please try again.");
    }

    /**
      * Prompts user to enter gallons purchased
      * 
      * @param userInput scanner for reading user input
      * @returns gallons amount entered by user
      */
    private static double promptForGallons(Scanner userInput) {
        System.out.print("Gallons purchased: ");
        return userInput.nextDouble();
    }

    /**
      * Validates if gallons amount is invalid (negative)
      * 
      * @param gallons gallons amount to validate
      * @returns true if amount is negative
      */
    private static boolean isInvalidGallons(double gallons) {
        return gallons < 0;
    }

    /**
      * Displays error message for invalid gallons input
      */
    private static void displayInvalidGallonsError() {
        System.out.println("Gallons cannot be negative. Please try again.");
    }

    /**
      * Processes a fuel transaction for a customer
      * 
      * @param customer customer to process transaction for
      * @param gallonsPurchased amount of fuel purchased
      * @param fleetNumber fleet number for display purposes
      */
    private static void processTransaction(Customer customer, double gallonsPurchased, int fleetNumber) {
        Transaction fuelTransaction = new Transaction(gallonsPurchased);
        int earnedPoints = RewardsCalculator.calculatePoints(fuelTransaction.getGallons());
        
        customer.addRewardsPoints(earnedPoints);
        customer.incrementTransactionCount();

        displayTransactionConfirmation(earnedPoints, fleetNumber, gallonsPurchased);
    }

    /**
      * Displays confirmation message for processed transaction
      * 
      * @param earnedPoints points earned from the transaction
      * @param fleetNumber customer's fleet number
      * @param gallonsPurchased amount of fuel purchased
      */
    private static void displayTransactionConfirmation(int earnedPoints, int fleetNumber, double gallonsPurchased) {
        System.out.printf("Added %d points to fleet %d (%.2f gallons * 7 points per gallon)%n",
            earnedPoints, fleetNumber, gallonsPurchased);
    }

    /**
      * Prompts user to enter their name
      * 
      * @param userInput scanner for reading user input
      * @returns user's name as entered
      */
    private static String promptForUserName(Scanner userInput) {
        System.out.print("Enter your name: ");
        return userInput.nextLine();
    }
}

