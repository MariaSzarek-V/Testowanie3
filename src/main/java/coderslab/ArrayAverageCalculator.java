package coderslab;

public class ArrayAverageCalculator {

    public static double calculateAverage(int[] arr) {
        if (arr == null || arr.length ==  0) {
            throw new IllegalArgumentException("Array cannot be null or empty");
        }

        int sum = 0;
        for ( int i : arr){
            sum += i;
        }
        return (double) sum / arr.length;
    }
}
