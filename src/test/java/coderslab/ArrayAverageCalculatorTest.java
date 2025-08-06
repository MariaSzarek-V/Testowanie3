package coderslab;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ArrayAverageCalculatorTest {

    @Test
    public void testCalculateAverage() {
        int[] arr = {1, 2, 3, 4, 5};
        double result = ArrayAverageCalculator.calculateAverage(arr);
        assertEquals(3.0, result, "Average = 3.0");
    }

    @Test
    public void testCalculateAverage_withPositiveNumbers_returnsCorrectAverage()  {
        int[] arr = {1, 2, 3, 4, 5};
        double result = ArrayAverageCalculator.calculateAverage(arr);
        assertEquals(3.0, result, 0.001, "Average = 3.0");
    }

    @Test
    public void testCalculateAverage_withNegativeNumbers_returnsCorrectAverage()  {
        int[] arr = {-1, -2, -3, -4, -5};
        double result = ArrayAverageCalculator.calculateAverage(arr);
        assertEquals(-3.0, result, 0.001, "Average = -3.0");
    }

    @Test
    public void testCalculateAverage_withMixedNumbers_returnsCorrectAverage(){
        int[] mixedNumbers = {-1, 1, -2, 2, -3, 3};
        double expectedAverage = 0.0;
        double actualAverage = ArrayAverageCalculator.calculateAverage(mixedNumbers);
        assertEquals(expectedAverage, actualAverage, 0.001);
    }
}