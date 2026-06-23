package myproject;

public class Calculator {
    public int add(int a, int b) {
        return a + b;
    }

    public int factorial(int n) {
        if (n <= 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }
}