package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Calculates simple interest from principal, rate, and time.
 *
 * @author Harsha
 * @since 24-12-2026
 */
public class SimpleInterest {
    private static final double PERCENTAGE_DIVISOR = 100.0;

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter Principal: ");
            double principal = input.nextDouble();

            System.out.print("Enter Rate of interest: ");
            double rate = input.nextDouble();

            System.out.print("Enter Time: ");
            double time = input.nextDouble();

            double simpleInterest = (principal * rate * time) / PERCENTAGE_DIVISOR;
            System.out.println("Simple Interest: " + simpleInterest);
        }
    }
}
