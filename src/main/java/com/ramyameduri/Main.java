package com.ramyameduri;

import java.util.Map;
import java.util.stream.Collectors;
import java.util.Comparator;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Transaction> transactions = List.of(
                new Transaction("T001", "C001",
                        new BigDecimal("500.00"),
                        LocalDate.of(2026, 1, 10), "DEPOSIT"),
                new Transaction("T002", "C001",
                        new BigDecimal("150.00"),
                        LocalDate.of(2026, 1, 11), "WITHDRAWAL"),
                new Transaction("T003", "C002",
                        new BigDecimal("200.00"),
                        LocalDate.of(2026, 1, 12), "DEPOSIT")
        );

        System.out.println("Banking Transaction Analyzer");
        transactions.forEach(System.out::println);
        BigDecimal totalDeposits = transactions.stream()
                .filter(transaction -> transaction.type().equals("DEPOSIT"))
                .map(Transaction::amount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalWithdrawals = transactions.stream()
                .filter(transaction -> transaction.type().equals("WITHDRAWAL"))
                .map(Transaction::amount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal netAmount = totalDeposits.subtract(totalWithdrawals);

        System.out.println("Total deposits: " + totalDeposits);
        System.out.println("Total withdrawals: " + totalWithdrawals);
        System.out.println("Net amount: " + netAmount);

        BigDecimal threshold = new BigDecimal("300.00");

        System.out.println("\nTransactions for manual review:");
        transactions.stream()
                .filter(transaction -> transaction.amount().compareTo(threshold) >= 0)
                .forEach(System.out::println);
        Map<String, List<Transaction>> byCustomer = transactions.stream()
                .collect(Collectors.groupingBy(Transaction::customerId));

        System.out.println("\nTransactions by customer:");
        byCustomer.forEach((customerId, customerTransactions) ->
                System.out.println(customerId + ": " + customerTransactions));

        System.out.println("\nTransactions sorted by amount:");
        transactions.stream()
                .sorted(Comparator.comparing(Transaction::amount))
                .forEach(System.out::println);

    }
}
