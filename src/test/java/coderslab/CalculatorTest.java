package coderslab;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {
    @Test
    public void testAddPositiveNumbers() {
        Calculator calculator = new Calculator();
        int result = calculator.add(3, 5);
        assertEquals(8, result);
    }

    @Test
    public void testAddNegativeNumbers() {
        Calculator calculator = new Calculator();
        int result = calculator.add(-3, -5);
        assertEquals(-8, result);
    }

    @Test
    public void testAddZeroToPositiveNumbers() {
        Calculator calculator = new Calculator();
        int result = calculator.add(0, 6);
        assertEquals(6, result);
    }


    @Test
    public void testAddZeroToZero() {
        Calculator calculator = new Calculator();
        int result = calculator.add(0, 0);
        assertEquals(0, result);
    }

    @Test
    public void testAdd_SumIsBiggerThanIntMax_shouldThrowArithmeticException() {
        // MAX_INT + 1 → przepełnienie
        Calculator calculator = new Calculator();
        assertThrows(ArithmeticException.class,
                () -> calculator.add(Integer.MAX_VALUE, 1));
    }


    @Test
    public void testSubtractPositiveNumbers() {
        Calculator calculator = new Calculator();
        int result = calculator.subtract(8, 5);
        assertEquals(3, result);
    }

    @Test
    public void testSubtractNegativeNumbers() {
        Calculator calculator = new Calculator();
        int result = calculator.subtract(-8, -5);
        assertEquals(-3, result);
    }

    @Test
    public void testSubtractZeroToPositiveNumbers() {
        Calculator calculator = new Calculator();
        int result = calculator.subtract(0, Integer.MAX_VALUE);
        assertEquals(-Integer.MAX_VALUE, result);
    }


    @Test
    public void testSubtractZeroToNegativeNumbers() {
        Calculator calculator = new Calculator();
        int result = calculator.subtract(-8, 0);
        assertEquals(-8, result);

    }

    @Test
    public void testMultiplyPositiveNumbers() {
        Calculator calculator = new Calculator();
        int result = calculator.multiply(2, 5);
        assertEquals(10, result);
    }

    @Test
    public void testMultiplyNegativeNumbers() {
        Calculator calculator = new Calculator();
        int result = calculator.multiply(-2, -5);
        assertEquals(10, result);
    }

    @Test
    public void testMultiplyZeroToPositiveNumbers() {
        Calculator calculator = new Calculator();
        int result = calculator.multiply(0, 6);
        assertEquals(0, result);
    }

}