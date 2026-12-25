package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Calculates the area of a circle from its radius.
 *
 * @author Harsha
 * @since 24-12-2026
 */
public class AreaOfCircle {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter the radius of the circle: ");
            double radius = input.nextDouble();

            double area = Math.PI * radius * radius;
            System.out.println("Area of the circle: " + area);
        }
    }
}
