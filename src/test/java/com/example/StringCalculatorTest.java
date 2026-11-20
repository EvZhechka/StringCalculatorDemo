package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StringCalculatorTest {
    @Test
    void testEmptyString() {
        assertEquals(0, StringCalculator.add(""));
    }

    @Test
    void testNullString() {
        assertEquals(0, StringCalculator.add(null));
    }

    @Test
    void testSingleNumber() {
        assertEquals(5, StringCalculator.add("5"));
    }

    @Test
    void testTwoNumbersWithNewline() {
        assertEquals(8, StringCalculator.add("3\n5"));
    }

    @Test
    void testNegativeNumbersThrowException() {
        assertThrows(IllegalArgumentException.class, () -> StringCalculator.add("1,-2,3"));
    }
    @Test
    void testMultipleNumbers() {
        assertEquals(15, StringCalculator.add("1,2,3,4,5"));
    }
}