package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Calculates the average of three user-entered numbers.
 *
 * @author Harsha
 * @since 24-12-2026
 */
public class AverageOfThreeNumbers {
    private static final double NUMBER_COUNT = 3.0;

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter the first number: ");
            double firstNumber = input.nextDouble();

            System.out.print("Enter the second number: ");
            double secondNumber = input.nextDouble();

            System.out.print("Enter the third number: ");
            double thirdNumber = input.nextDouble();

            double average = (firstNumber + secondNumber + thirdNumber) / NUMBER_COUNT;
            System.out.println("Average: " + average);
        }
    }
}
