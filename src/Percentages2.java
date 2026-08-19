/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author DELL
 */
import java.util.Scanner;

public class Percentages2 {
    public static void main(String[] args) {
        // Create a Scanner object to read user keyboard inputs
        Scanner input = new Scanner(System.in);

        // Prompt user and read the first double value
        System.out.print("Enter the first double value: ");
        double num1 = input.nextDouble();

        // Prompt user and read the second double value
        System.out.print("Enter the second double value: ");
        double num2 = input.nextDouble();

        // Close the scanner resource
        input.close();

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

