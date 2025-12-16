package com.klu.spv.exception;

import java.util.Scanner;

public class WeakPasswordExceptionDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        System.out.println("===== PASSWORD STRENGTH CHECKER =====");

        while (true) {
            System.out.println("\n1. Check Password Strength");
            System.out.println("2. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {

                case 1:
                    System.out.print("Enter password: ");
                    String password = sc.nextLine();

                    try {
                        checkPasswordStrength(password);
                        System.out.println("Password Accepted (Strong Password)");
                    } catch (WeakPasswordException e) {
                        System.out.println(" Weak Password!");
                        System.out.println("Reason: " + e.getMessage());
                    }
                    break;

                case 2:
                    System.out.println("Exiting Program...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    // Password strength validation method
    private static void checkPasswordStrength(String password)
            throws WeakPasswordException {

        if (password.length() < 8) {
            throw new WeakPasswordException(
                    "Password must contain at least 8 characters");
        }

        if (!password.matches(".*[A-Z].*")) {
            throw new WeakPasswordException(
                    "Password must contain at least one uppercase letter");
        }

        if (!password.matches(".*[0-9].*")) {
            throw new WeakPasswordException(
                    "Password must contain at least one digit");
        }

        if (!password.matches(".*[@#$%!^&*()].*")) {
            throw new WeakPasswordException(
                    "Password must contain at least one special character");
        }
    }
}
