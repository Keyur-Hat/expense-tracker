package io.github.keyurhat.expense;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;

public class ExpenseTest {

    @Test
    void createValidExpense() {
        Expense expense = new Expense("1", LocalDate.of(2026, 12, 29), Category.FOOD, new BigDecimal("250.00"),
                "lunch");

        assertEquals(Category.FOOD, expense.category());
        assertEquals(new BigDecimal("250.00"), expense.amount());
    }

    @Test
    void rejectsZeroAmount() {
        assertThrows(IllegalArgumentException.class, () -> new Expense("2", LocalDate.of(2026, 12, 29),
                Category.FOOD, new BigDecimal("0.00"), "free"));
    }

    @Test
    void rejectsNegativeAmount() {
        assertThrows(IllegalArgumentException.class, () -> new Expense("2", LocalDate.of(2026, 12, 29),
                Category.FOOD, new BigDecimal("-2.00"), "free"));
    }

    @Test
    void missingCategory() {
        assertThrows(NullPointerException.class, () -> new Expense("2", LocalDate.of(2026, 12, 29),
                null, new BigDecimal("2.00"), "free"));
    }

    @Test
    void replacesNullNoteWithEmptyText() {
        Expense expense = new Expense("4", LocalDate.of(2026, 12, 29),
                Category.FOOD, new BigDecimal("2.00"), null);

        assertEquals("", expense.note());
    }

}
