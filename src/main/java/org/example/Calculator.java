package org.example;

public class Calculator
{

    public int add(int a, int b) {
        return a+b;
    }

    public int subtract(int a, int b) {
        return a-b;
    }

    public int multiply(int a, int b) {
        return a*b;
    }

    public int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Division by zero is not allowed.");
        }
        return a/b;
    }

    public int power(int base, int exponent) {
        if (exponent < 0) {
            throw new IllegalArgumentException("Exponent doit etre non-negative");
        }

        if (exponent == 0) {
            return 1;
        }

        int result = 1;
        for (int i = 0; i < exponent; i++) {
            result *= base;
        }
        return result;
    }

    public boolean isEven(int number) {
        return number % 2 == 0;
    }

    public int absoluteValue(int number) {
        return number >= 0 ? number : -number;
    }

    public int modulo(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Modulo par zero est inacceptable.");
        }
        return a % b;
    }
}
