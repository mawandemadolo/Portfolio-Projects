# Banking Teller System

A comprehensive banking system that audits efficiency and accuracy of bank tellers through transaction processing and queue management.

## Overview

This application simulates a banking environment with multiple tellers processing customer transactions. It demonstrates professional software development practices including comprehensive exception handling, object-oriented design, and audit reporting.

## Features

- **Multi-Teller Processing**: Two tellers handle customer transactions alternately
- **Queue Management**: Customers are processed in order with proper queue handling
- **Transaction Types**: Supports deposits and withdrawals based on customer position
- **Audit Reporting**: Generates detailed reports showing all transactions and final balances
- **Exception Handling**: Comprehensive error handling with try-catch blocks throughout
- **Professional Documentation**: Complete JavaDoc documentation for all classes

## Architecture

### Core Classes

- **`Main`**: Application entry point with error handling and execution flow
- **`BankingSystem`**: Central system managing customer queue and teller operations
- **`Customer`**: Represents individual customers with names and positions
- **`Teller`**: Handles transaction processing and maintains drawer balance
- **`Transaction`**: Records individual transaction details

### Design Patterns

- **Queue Management**: First-in-first-out customer processing
- **Alternating Assignment**: Customers distributed between tellers based on position
- **Comprehensive Logging**: All transactions recorded for audit purposes

## Transaction Logic

Customers are assigned transaction types based on their position in queue:
- **Positions 1, 2, 4, 5, 7, 8, 11**: $100 deposits or $475 deposits
- **Positions 3, 6, 9, 12**: $250 withdrawals

## Usage

```bash
javac *.java
java Main
```

## Sample Output

```
=== BANKING TELLER AUDIT REPORT ===

TELLER 1 CUSTOMERS:
  Jennifer Figueroa (Position 1): Deposit $100.00
  Amanda Schwartz (Position 3): Withdrawal $250.00
  Melissa Hoffman (Position 5): Deposit $475.00
  ...
Final Drawer Balance: $1325.00

TELLER 2 CUSTOMERS:
  Heather Mcgee (Position 2): Deposit $100.00
  Nicole Yoder (Position 4): Deposit $100.00
  ...
Final Drawer Balance: $1200.00
```

## Key Technical Features

### Exception Handling
- **RuntimeException**: System initialization failures
- **NullPointerException**: Null customer data validation
- **IllegalArgumentException**: Invalid customer creation
- **IndexOutOfBoundsException**: Array access protection

### Professional Practices
- Complete JavaDoc documentation
- Defensive programming with validation
- Clean separation of concerns
- Comprehensive error reporting
- Resource management best practices

## Skills Demonstrated

- **Object-Oriented Programming**: Clean class design with proper encapsulation
- **Exception Handling**: Multi-level error handling and recovery
- **Collections**: ArrayList usage for queue management
- **Business Logic**: Real-world banking transaction processing
- **Documentation**: Professional JavaDoc standards
- **Error Recovery**: Graceful handling of various failure scenarios

## Author

**Mawande Madolo** - Version 1.0

---

*This project demonstrates professional Java development practices suitable for enterprise banking applications.*