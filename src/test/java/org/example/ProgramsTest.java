package org.example;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ProgramsTest {

    private final Programs programs = new Programs();

    @Test
    public void testCalculateFactorial() {
        Assert.assertEquals(programs.calculateFactorial(0), 1L);
        Assert.assertEquals(programs.calculateFactorial(5), 120L);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testCalculateFactorialNegative() {
        programs.calculateFactorial(-5);
    }

    @Test
    public void testCalculateTriangleArea() {
        Assert.assertEquals(programs.calculateTriangleArea(4.0, 5.0), 10.0);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testCalculateTriangleAreaInvalid() {
        programs.calculateTriangleArea(-1.0, 5.0);
    }


    @DataProvider(name = "inlineOperationsProvider")
    public Object[][] provideOperations() {
        return new Object[][] {
                { 2.0, 3.0, "+", 5.0 },
                { 10.5, 4.5, "+", 15.0 },
                { 5.0, 3.0, "-", 2.0 },
                { 3.0, 4.0, "*", 12.0 },
                { 10.0, 2.0, "/", 5.0 }
        };
    }

    @Test(dataProvider = "inlineOperationsProvider")
    public void testPerformOperationInline(double a, double b, String op, double expected) {
        Assert.assertEquals(programs.performOperation(a, b, op), expected, 0.0001);

    }

    @Test(expectedExceptions = ArithmeticException.class)
    public void testDivisionByZero() {
        programs.performOperation(5, 0, "/");
    }

    // 4. Тесты сравнения чисел
    @Test
    public void testCompareNumbers() {
        Assert.assertTrue(programs.compareNumbers(10, 5) > 0);
        Assert.assertTrue(programs.compareNumbers(2, 7) < 0);
        Assert.assertEquals(programs.compareNumbers(4, 4), 0);
    }
}
