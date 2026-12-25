package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Calculates the perimeter of a rectangle from its length and width.
 *
 * @author Harsha
 * @since 24-12-2026
 */
public class PerimeterOfRectangle {
    private static final double PERIMETER_FACTOR = 2.0;

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter the length of the rectangle: ");
            double length = input.nextDouble();

            System.out.print("Enter the width of the rectangle: ");
            double width = input.nextDouble();

            double perimeter = PERIMETER_FACTOR * (length + width);
            System.out.println("Perimeter of the rectangle: " + perimeter);
        }
    }
}
