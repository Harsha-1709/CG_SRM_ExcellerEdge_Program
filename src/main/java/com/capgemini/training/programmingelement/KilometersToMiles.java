package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Converts a distance in kilometers to miles.
 *
 * @author Harsha
 * @since 24-12-2026
 */
public class KilometersToMiles {
    private static final double KM_TO_MILES_FACTOR = 0.621371;

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter distance in kilometers: ");
            double kilometers = input.nextDouble();

            double miles = kilometers * KM_TO_MILES_FACTOR;
            System.out.println("Distance in miles: " + miles);
        }
    }
}
