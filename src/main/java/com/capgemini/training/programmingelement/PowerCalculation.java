package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Calculates base raised to exponent without using loops or conditionals.
 *
 * @author Harsha
 * @since 24-12-2026
 */
public class PowerCalculation {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter the base: ");
            double base = input.nextDouble();

            System.out.print("Enter the exponent: ");
            double exponent = input.nextDouble();

            // Use Math.pow to satisfy the constraint against loops and conditionals.
            double result = Math.pow(base, exponent);
            System.out.println("Result: " + result);
        }
    }
}
