package com.ramyameduri;

import java.math.BigDecimal;
import java.time.LocalDate;

public record Transaction(
        String transactionId,
        String customerId,
        BigDecimal amount,
        LocalDate date,
        String type
) {
    public Transaction {
        if (transactionId == null || transactionId.isBlank()) {
            throw new IllegalArgumentException("Transaction ID is required");
        }
        if (customerId == null || customerId.isBlank()) {
            throw new IllegalArgumentException("Customer ID is required");
        }
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
        if (date == null) {
            throw new IllegalArgumentException("Date is required");
        }
        if (!"DEPOSIT".equals(type) && !"WITHDRAWAL".equals(type)) {
            throw new IllegalArgumentException("Type must be DEPOSIT or WITHDRAWAL");
        }
    }
}
