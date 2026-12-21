# Banking Transaction Analyzer

A Java console application that analyzes synthetic banking transactions.

## Features

- Calculates total deposits, withdrawals, and net amount
- Flags transactions at or above a threshold for manual review
- Groups transactions by customer
- Sorts transactions by amount
- Validates transaction details

## Technologies

Java 21, Maven, Java Streams, Collections, BigDecimal, and JUnit.

## Run the application

1. Open the project in IntelliJ IDEA with Java 21 configured.
2. Open `Main.java` under `src/main/java/com/ramyameduri`.
3. Run the `main` method.

The sample transactions and review threshold are currently defined in `Main.java`.

## Run the tests

In IntelliJ's Maven panel, open **Lifecycle** and run **test**.

## Note

All transaction data is synthetic. A flagged transaction is identified for manual review, not automatically considered fraudulent.
