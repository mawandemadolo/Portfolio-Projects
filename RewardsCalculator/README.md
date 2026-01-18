# Rewards Points Calculator

A Java application that processes gas station customer data, calculates rewards points, and generates transaction reports.

## Overview

The Rewards Points Calculator is a console-based application that manages a fleet customer rewards program. It reads customer data from CSV files, processes fuel transactions interactively, and generates detailed reports showing earned points and transaction counts.

## Features

- **Customer Data Management**: Load customer information from CSV files
- **Interactive Transaction Processing**: Capture fuel purchases through console input
- **Rewards Calculation**: Award 7 points per gallon of fuel purchased
- **Report Generation**: Create detailed reports with customer points and transaction counts
- **Input Validation**: Validate fleet numbers and fuel amounts
- **Error Handling**: Comprehensive error handling for file operations and user input

## Requirements

- Java 21 or higher
- Maven 3.6 or higher

## Project Structure

```
RewardsPointsCalculator/
├── src/
│   ├── main/java/org/example/
│   │   ├── Main.java              # Main application entry point
│   │   ├── Customer.java          # Customer data model
│   │   ├── Transaction.java       # Transaction data model
│   │   ├── RewardsCalculator.java # Points calculation logic
│   │   └── FileManager.java       # File I/O operations
│   └── test/java/org/example/     # Unit tests
├── input.csv                      # Customer data input file
├── report.txt                     # Generated rewards report
└── pom.xml                        # Maven configuration
```

## Installation

1. Clone the repository:
   ```bash
   git clone <repository-url>
   cd RewardsPointsCalculator
   ```

2. Build the project:
   ```bash
   mvn clean compile
   ```

3. Run tests:
   ```bash
   mvn test
   ```

## Usage

### Running the Application

```bash
mvn exec:java -Dexec.mainClass="org.example.Main"
```

Or compile and run directly:
```bash
mvn clean package
java -cp target/classes org.example.Main
```

### Input File Format

The application expects an `input.csv` file with the following format:
```csv
70,Barrett,70,4559
96,Bradshaw,96,9788
73,Charlton,62,9480
```

**CSV Fields:**
- Field 1: Customer ID (not used)
- Field 2: Customer Name (not used)
- Field 3: Fleet Number (unique identifier)
- Field 4: Initial Rewards Points

### Interactive Usage

1. The application loads customer data and displays the count
2. Enter fleet numbers and gallons for each transaction
3. Enter `0` as fleet number to finish and generate report
4. View the generated `report.txt` file

**Example Session:**
```
Rewards Points Calculator
Loaded 6 customers from input.csv

Capture transactions (fleet number and gallons). Enter 0 for fleet number to finish and write output.

Fleet Number: 70
Gallons purchased: 15.5
Added 109 points to fleet 70 (15.50 gallons * 7 points per gallon)

Fleet Number: 0

Report generated: report.txt
```

### Output Format

The generated `report.txt` contains:
```
70,5259,1
96,11188,1
62,11580,1
```

**Report Fields:**
- Fleet Number
- Total Rewards Points
- Transaction Count

## Rewards Calculation

- **Rate**: 7 points per gallon
- **Rounding**: Gallons are rounded to the nearest whole number
- **Formula**: `points = Math.round(gallons) * 7`

## Error Handling

- **Invalid Fleet Numbers**: Displays error and prompts again
- **Negative Gallons**: Validates input and shows error message
- **File Errors**: Catches and displays IOException details
- **Resource Management**: Automatic cleanup of Scanner resources

## Development

### Building

```bash
mvn clean compile
```

### Testing

```bash
mvn test
```

### Packaging

```bash
mvn package
```

## Architecture

The application follows a clean, modular design:

- **Main**: Application orchestration and user interaction
- **Customer**: Data model for customer information
- **Transaction**: Data model for fuel transactions
- **RewardsCalculator**: Business logic for points calculation
- **FileManager**: File I/O operations for CSV and reports

## Author

**Mawande Madolo** - Version 1.0

## License

This project is for educational purposes.