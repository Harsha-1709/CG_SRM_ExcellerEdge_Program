package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Calculates the volume of a cylinder from its radius and height.
 *
 * @author Harsha
 * @since 24-12-2026
 */
public class VolumeOfCylinder {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter the radius of the cylinder: ");
            double radius = input.nextDouble();

            System.out.print("Enter the height of the cylinder: ");
            double height = input.nextDouble();

            double volume = Math.PI * radius * radius * height;
            System.out.println("Volume of the cylinder: " + volume);
        }
    }
}
