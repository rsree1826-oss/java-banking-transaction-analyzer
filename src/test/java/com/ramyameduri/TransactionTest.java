package com.ramyameduri;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TransactionTest {

    @Test
    void acceptsValidTransaction() {
        Transaction transaction = new Transaction(
                "T001", "C001", new BigDecimal("500.00"),
                LocalDate.of(2026, 1, 10), "DEPOSIT"
        );

        assertEquals("T001", transaction.transactionId());
    }

    @Test
    void rejectsNegativeAmount() {
        assertThrows(IllegalArgumentException.class, () ->
                new Transaction(
                        "T002", "C001", new BigDecimal("-10.00"),
                        LocalDate.of(2026, 1, 10), "DEPOSIT"
                )
        );
    }

    @Test
    void rejectsUnknownType() {
        assertThrows(IllegalArgumentException.class, () ->
                new Transaction(
                        "T003", "C001", new BigDecimal("10.00"),
                        LocalDate.of(2026, 1, 10), "TRANSFER"
                )
        );
    }
}
