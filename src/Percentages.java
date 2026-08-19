/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author DELL
 */
public class Percentages {
    public static void main(String[] args) {
        // Assign values to the two double variables
        double num1 = 2.0;
        double num2 = 5.0;

        // First call: passing variables in original order
        computePercent(num1, num2);

        // Second call: passing variables in reverse order
        computePercent(num2, num1);
    }

    public static void computePercent(double x, double y) {
        // Calculate the percentage of the first number relative to the second
        double percent = (x / y) * 100;
        
        // Display the results
        System.out.println(x + " is " + percent + " percent of " + y);
    }
}

