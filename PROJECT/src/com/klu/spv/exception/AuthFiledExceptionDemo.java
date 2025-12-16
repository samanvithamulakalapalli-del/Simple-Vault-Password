package com.klu.spv.exception;

public class AuthFiledExceptionDemo {

    public static void main(String[] args) {

        System.out.println("=== AuthFailedException Demo ===");

        try {
            authenticate("admin", "wrongPassword");
        } catch (AuthFailedException e) {
            System.out.println("Authentication Failed!");
            System.out.println("Reason: " + e.getMessage());
        }

        System.out.println("Demo Finished.");
    }

    // Method that simulates authentication
    private static void authenticate(String username, String password)
            throws AuthFailedException {

        String correctPassword = "admin123";

        if (!password.equals(correctPassword)) {
            throw new AuthFailedException("Invalid username or password");
        }

        System.out.println("Authentication Successful!");
    }
}
