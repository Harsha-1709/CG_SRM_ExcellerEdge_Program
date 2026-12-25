package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Calculates the sum of two user-entered numbers.
 *
 * @author Harsha
 * @since 24-12-2026
 */
public class AddTwoNumbers {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter the first number: ");
            double firstNumber = input.nextDouble();

            System.out.print("Enter the second number: ");
            double secondNumber = input.nextDouble();

            double sum = firstNumber + secondNumber;
            System.out.println("Sum: " + sum);
        }
    }
}
