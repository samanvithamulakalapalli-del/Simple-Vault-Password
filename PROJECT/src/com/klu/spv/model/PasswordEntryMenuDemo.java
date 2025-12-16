package com.klu.spv.model;

import java.util.Scanner;

public class PasswordEntryMenuDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        PasswordEntry entry = null; // to store one password entry

        while (true) {
            System.out.println("\n===== PASSWORD ENTRY MENU =====");
            System.out.println("1. Add Password Entry");
            System.out.println("2. View Password Entry");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {

                case 1:
                    System.out.print("Enter Site Name: ");
                    String site = sc.nextLine();

                    System.out.print("Enter Username: ");
                    String username = sc.nextLine();

                    System.out.print("Enter Encrypted Password: ");
                    String encryptedPassword = sc.nextLine();

                    entry = new PasswordEntry(site, username, encryptedPassword);
                    System.out.println(" Password Entry Added Successfully!");
                    break;

                case 2:
                    if (entry == null) {
                        System.out.println(" No Password Entry Found!");
                    } else {
                        System.out.println("\n=== Stored Password Entry ===");
                        System.out.println("Site: " + entry.getSite());
                        System.out.println("Username: " + entry.getUsername());
                        System.out.println("Encrypted Password: " + entry.getEncryptedPassword());
                        System.out.println("Created On: " + entry.getCreatedDate());
                    }
                    break;

                case 3:
                    System.out.println("Exiting program... Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println(" Invalid choice. Please try again.");
            }
        }
    }
}
