package com.chatura.calculator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class CalculatorTest {
    private final Calculator calculator = new Calculator();

    @Test
    void addsNumbers() {
        assertEquals(15, calculator.add(10, 5));
    }

    @Test
    void subtractsNumbers() {
        assertEquals(5, calculator.subtract(10, 5));
    }

    @Test
    void multipliesNumbers() {
        assertEquals(50, calculator.multiply(10, 5));
    }

    @Test
    void dividesWithoutTruncating() {
        assertEquals(2.0, calculator.divide(10, 5), 0.0);
        assertEquals(3.5, calculator.divide(7, 2), 0.0);
    }

    @Test
    void throwsWhenDividingByZero() {
        assertThrows(ArithmeticException.class, () -> calculator.divide(10, 0));
    }

    @Test
    void calculatesModulus() {
        assertEquals(1, calculator.modulus(10, 3));
    }

    @Test
    void throwsWhenCalculatingModulusByZero() {
        assertThrows(ArithmeticException.class, () -> calculator.modulus(10, 0));
    }
}
