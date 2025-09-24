package com.example;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Test class for Calculator with some intentional test failures
 */
public class CalculatorTest {
    
    private Calculator calculator = new Calculator();
    
    @Test
    public void testAdd() {
        assertEquals(5, calculator.add(2, 3));
        assertEquals(0, calculator.add(-1, 1));
        assertEquals(-5, calculator.add(-2, -3));
    }
    
    @Test
    public void testSubtract() {
        assertEquals(1, calculator.subtract(3, 2));
        assertEquals(-1, calculator.subtract(2, 3));
        assertEquals(0, calculator.subtract(5, 5));
    }
    
    @Test
    public void testMultiply() {
        assertEquals(6, calculator.multiply(2, 3));
        assertEquals(0, calculator.multiply(0, 5));
        assertEquals(-6, calculator.multiply(-2, 3));
    }
    
    @Test
    public void testDivide() {
        // This test will fail due to compilation errors in the divide method
        assertEquals(2.0, calculator.divide(6, 3), 0.001);
        assertEquals(0.5, calculator.divide(1, 2), 0.001);
    }
    
    @Test
    public void testGetName() {
        assertEquals("Test Calculator", calculator.getName());
    }
    
    @Test
    public void testSetName() {
        calculator.setName("New Calculator");
        assertEquals("New Calculator", calculator.getName());
    }
}
