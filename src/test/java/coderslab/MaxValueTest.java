package coderslab;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;



public class MaxValueTest {
    @Test
    public void testGetMaxValue() {
        int[] list = {1, 2, 3, 4};

        int result = MaxValue.getMaxValue(list);

        assertEquals(4, result);
    }

    @Test
    public void testGetMaxValue_negativeValues() {

        int[] list = {-5, -10, -3, -7};

        int result = MaxValue.getMaxValue(list);

        assertEquals(-3, result);
    }

    @Test
    public void testGetMaxValue_emptyList_shouldThrowRuntimeException() {
        // Arrange
        int[] list = {};

        // Act & Assert
        assertThrows(RuntimeException.class, () -> {
            MaxValue.getMaxValue(list);
        });
    }

}

