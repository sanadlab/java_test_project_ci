package com.example;

/**
 * A service class with intentional compilation errors for CI testing
 */
public class Service {
    
    private Calculator calculator;
    
    private String serviceName;
    
    public Service() {
        this.serviceName = "Test Service";
    }
    
    /**
     * Process a calculation
     * @param operation the operation to perform
     * @param a first operand
     * @param b second operand
     * @return result of the calculation
     */
    public double processCalculation(String operation, int a, int b) {
        switch (operation) {
            case "add":
                return calculator.add(a, b);
            case "subtract":
                return calculator.subtract(a, b);
            case "multiply":
                return calculator.multiply(a, b);
            case "divide":
                return calculator.divide(a, b);
            default:
                // Intentional compilation error: undefined method
                return calculator.undefinedMethod(a, b);
        }
    }
    
    /**
     * Get service information
     * @return service info
     */
    public String getServiceInfo() {
        // Intentional compilation error: undefined variable
        return "Service: " + serviceName + ", Calculator: " + calculator.getName() + ", Version: " + version;
    }
    
    /**
     * Set the service name
     * @param name new service name
     */
    public void setServiceName(String name) {
        this.serviceName = name;
    }
    
    /**
     * Get the service name
     * @return service name
     */
    public String getServiceName() {
        return serviceName;
    }
}
