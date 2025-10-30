package com.incubyte;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StringCalculatorServiceTest {
    private final StringCalculatorService calculator = new StringCalculatorService();

    @Test
    void returnsZeroForEmptyString() {
        assertEquals(0, calculator.add(""));
    }

    @Test
    void returnsNumberForSingleNumber() {
        assertEquals(5, calculator.add("5"));
    }

    @Test
    void returnsSumForTwoNumbers() {
        assertEquals(3, calculator.add("1,2"));
    }

    @Test
    void returnsSumForMultipleNumbers() {
        assertEquals(6, calculator.add("1,2,3"));
    }

    @Test
    void handlesNewlineDelimiter() {
        assertEquals(6, calculator.add("1\n2,3"));
    }

    @Test
    void handlesCustomDelimiter() {
        assertEquals(3, calculator.add("//;\n1;2"));
    }

    @Test
    void throwsExceptionForNegativeNumbers() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            calculator.add("-1,2");
        });
        assertEquals("negatives not allowed: -1", exception.getMessage());
    }

    @Test
    void throwsExceptionForMultipleNegativeNumbers() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            calculator.add("-1,2,-3");
        });
        assertEquals("negatives not allowed: -1, -3", exception.getMessage());
    }
}
