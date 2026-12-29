package io.github.keyurhat.expense;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

public record Expense(String id, LocalDate date, Category category, BigDecimal amount, String note) {

    public Expense {
        Objects.requireNonNull(id, "ID is required");
        Objects.requireNonNull(date, "Date is required");
        Objects.requireNonNull(amount, "Amount is required");
        Objects.requireNonNull(category, "Category is required");
        note = Objects.requireNonNullElse(note, "");
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount cannot be zero or negative");
        }
    }

}
