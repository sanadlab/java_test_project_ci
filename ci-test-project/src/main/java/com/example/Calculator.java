package com.example;

/**
 * A calculator class with intentional compilation errors for CI testing
 */
public class Calculator {
    
    private String name;
    
    public Calculator() {
        this.name = "Test Calculator";
    }
    
    /**
     * Add two numbers
     * @param a first number
     * @param b second number
     * @return sum of a and b
     */
    public int add(int a, int b) {
        return a + b;
    }
    
    /**
     * Subtract two numbers
     * @param a first number
     * @param b second number
     * @return difference of a and b
     */
    public int subtract(int a, int b) {
        return a - b;
    }
    
    /**
     * Multiply two numbers
     * @param a first number
     * @param b second number
     * @return product of a and b
     */
    public int multiply(int a, int b) {
        return a * b;
    }
    
    /**
     * Divide two numbers - this method has intentional errors
     * @param a dividend
     * @param b divisor
     * @return quotient of a and b
     */
    public double divide(int a, int b) {
        // Intentional compilation error: undefined variable
        int result = a / b;
        // Intentional compilation error: undefined variable
        return result + undefinedVariable;
    }
    
    /**
     * Get the calculator name
     * @return calculator name
     */
    public String getName() {
        return name;
    }
    
    /**
     * Set the calculator name
     * @param name new name
     */
    public void setName(String name) {
        this.name = name;
    }
}
