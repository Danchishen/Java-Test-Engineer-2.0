package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class ProgramsTest {

    private final Programs programs = new Programs();

    @Test
    void testCalculateFactorial() {
        assertEquals(1, programs.calculateFactorial(0));
        assertEquals(1, programs.calculateFactorial(1));
        assertEquals(120, programs.calculateFactorial(5));
        assertEquals(3628800, programs.calculateFactorial(10));
    }

    @Test
    void testCalculateFactorialNegativeThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> programs.calculateFactorial(-1));
        assertThrows(IllegalArgumentException.class, () -> programs.calculateFactorial(-10));
    }

    @Test
    void testCalculateTriangleArea() {
        assertEquals(10.0, programs.calculateTriangleArea(4.0, 5.0));
        assertEquals(0.5, programs.calculateTriangleArea(1.0, 1.0));
        assertEquals(37.5, programs.calculateTriangleArea(10.0, 7.5));
    }

    @Test
    void testCalculateTriangleAreaInvalidArguments() {
        assertThrows(IllegalArgumentException.class, () -> programs.calculateTriangleArea(0, 5.0));
        assertThrows(IllegalArgumentException.class, () -> programs.calculateTriangleArea(4.0, -2.0));
        assertThrows(IllegalArgumentException.class, () -> programs.calculateTriangleArea(-3.0, -3.0));
    }

    @ParameterizedTest(name = "Тест #{index}: {0} {2} {1} = {3}")
    @CsvFileSource(resources = "/operations_data.csv", numLinesToSkip = 1)
    void testPerformOperationWithCsv(double a, double b, String op, double expected) {
        assertEquals(expected, programs.performOperation(a, b, op), 0.0001);
    }

    @ParameterizedTest
    @CsvSource({
            "10, 2, +, 12",
            "20, 5, -, 15",
            "3, 3, *, 9",
            "9, 3, /, 3"
    })
    void testPerformOperationInline(double a, double b, String op, double expected) {
        assertEquals(expected, programs.performOperation(a, b, op));
    }

    @Test
    void testPerformOperationExceptions() {
        assertThrows(ArithmeticException.class, () -> programs.performOperation(5, 0, "/"));
        assertThrows(IllegalArgumentException.class, () -> programs.performOperation(5, 2, "^"));
    }


    @Test
    void testCompareNumbers() {
        assertTrue(programs.compareNumbers(10, 5) > 0);
        assertTrue(programs.compareNumbers(-5, 5) < 0);
        assertEquals(0, programs.compareNumbers(42, 42));
    }
}
