package com.klu.spv.policy;

public class PasswordPolicyDemo {

    public static void main(String[] args) {

        System.out.println("=== Password Policy Demo ===");

        // Test passwords
        String password1 = "password";
        String password2 = "Password1";
        String password3 = "Password1!";
        String password4 = "MyStrong@123";

        // Check each password
        testPassword(password1);
        testPassword(password2);
        testPassword(password3);
        testPassword(password4);
    }

    // Helper method to test passwords
    private static void testPassword(String password) {
        System.out.println("\nPassword: " + password);

        if (PasswordPolicy.isStrong(password)) {
            System.out.println("Result: ✔ Strong Password");
        } else {
            System.out.println("Result: ❌ Weak Password");
        }
    }
}
