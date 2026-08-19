package com.mycompany.percentages;

public class Percentages {
    
    // This is the method that does the calculation
    public static void computePercent(double num1, double num2) {
        double percent = (num1 / num2) * 100;
        System.out.println(num1 + " is " + percent + " percent of " + num2 + ".");
    }

    public static void main(String[] args) {
        double first = 2.0;
        double second = 5.0;
        
        // Call method the first time
        computePercent(first, second);
        
        // Call method the second time, in reverse order
        computePercent(second, first);
    }
}
