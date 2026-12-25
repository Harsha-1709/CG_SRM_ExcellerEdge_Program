package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Converts temperature from Celsius to Fahrenheit.
 *
 * @author Harsha
 * @since 24-12-2026
 */
public class CelsiusToFahrenheit {
    private static final double SCALE_NUMERATOR = 9.0;
    private static final double SCALE_DENOMINATOR = 5.0;
    private static final double FAHRENHEIT_OFFSET = 32.0;

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter temperature in Celsius: ");
            double celsius = input.nextDouble();

            // Use floating-point literals to avoid integer division truncation.
            double fahrenheit = (celsius * SCALE_NUMERATOR / SCALE_DENOMINATOR) + FAHRENHEIT_OFFSET;
            System.out.println("Temperature in Fahrenheit: " + fahrenheit);
        }
    }
}
