package com.example.hoge_souther;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

/**
 * The model, driven from Java.
 *
 * <p>The `example` rows in src/main/souther already pin the rules down at compile
 * time. What is left for a test here is the boundary: that the module's types arrive
 * in Java under their own names, and that what cannot be a loan comes back as a value
 * to read rather than as an exception to catch.
 */
class ReturnBookTest {

    @Test
    void aLoanTheDeskTakesBackComesBackAsAValue() {
        ReturnBookResult answer = ReturnBook.of().apply(
                "Souther in Action", LocalDate.of(2026, 4, 1), 14L,
                LocalDate.of(2026, 4, 16));

        Returned returned = assertInstanceOf(Returned.class, answer);
        assertEquals(14L, returned.lentFor().value());
    }

    @Test
    void anEmptyTitleIsAnAnswerAndNotAnException() {
        assertInstanceOf(NoTitle.class, ReturnBook.of().apply(
                "", LocalDate.of(2026, 4, 1), 14L, LocalDate.of(2026, 4, 10)));
    }
}
