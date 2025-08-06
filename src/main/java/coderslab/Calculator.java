package coderslab;


public class Calculator {

    int add(int a, int b) {
        long sum = (long) a+b;

        if (sum< Integer.MIN_VALUE || sum >Integer.MAX_VALUE){
            throw new ArithmeticException();
        } else {
            return (int) sum;
        }
    }

    int subtract(int a, int b) {
        long result = (long) a - b;
        if (result < Integer.MIN_VALUE || result > Integer.MAX_VALUE){
            throw new ArithmeticException();
        }
        return (int) result;
    }

    int multiply(int a, int b) {
        long multi = (long) a*b;
        if (multi< Integer.MIN_VALUE || multi >Integer.MAX_VALUE) {
            throw new ArithmeticException();
        } else {
            return (int) multi;
        }
    }
}
