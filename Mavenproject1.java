/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject1;
import java.util.Scanner;
/**
 *
 * @author HP
 */
public class Mavenproject1 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // --- WELCOME GREETING ---
        System.out.println("******************************************");
        System.out.println("* *");
        System.out.println("* WELCOME TO THE SECURE SYSTEM      *");
        System.out.println("* *");
        System.out.println("******************************************");
        System.out.println("Let's get started by creating your account.\n");

        // Variables to store data after registration
        String registeredUser = "";
        String registeredPass = "";
        String registeredPhone = "";
        String firstName = "";
        String lastName = "";

        // 1. Get Personal Names
        System.out.print("Enter First Name: ");
        firstName = input.nextLine();
        System.out.print("Enter Last Name: ");
        lastName = input.nextLine();

        // 2. Username Registration Loop
        boolean isRegUserValid = false;
        while (!isRegUserValid) {
            System.out.println("\nCreate Username (must contain _ and be max 5 chars):");
            registeredUser = input.nextLine();
            
            if (registeredUser.contains("_") && registeredUser.length() <= 5) {
                System.out.println("Username successfully captured.");
                isRegUserValid = true; 
            } else {
                System.out.println(">> Error: Username format is incorrect and must contain a Underscore. Try again.");
            }
        }

        // 3. Phone Number Registration Loop
        boolean isPhoneValid = false;
        // Allows 0... (10 digits) or +27... (12 chars total)
        String phoneRegex = "^(|\\+27)[6-8][0-9]{8}$";

        while (!isPhoneValid) {
            System.out.println("\nEnter South African Phone Number (e.g.,+27831234567):");
            registeredPhone = input.nextLine().trim();

            if (registeredPhone.matches(phoneRegex)) {
                System.out.println("Phone number successfully captured.");
                isPhoneValid = true;
            } else {
                System.out.println(">> Error: Invalid SA format. Use 10 digits starting with +27 format.");
            }
        }

        // 4. Password Registration Loop
        boolean isRegPassValid = false;
        while (!isRegPassValid) {
            System.out.println("\nCreate Password (Approximatley 8+ chars, Capital, Number, Special):");
            registeredPass = input.nextLine();

            boolean hasCap = !registeredPass.equals(registeredPass.toLowerCase());
            boolean hasNum = registeredPass.matches(".*\\d.*");
            boolean hasSpec = registeredPass.matches(".*[^a-zA-Z0-9].*");
            boolean hasLen = registeredPass.length() >= 8;

            if (hasCap && hasNum && hasSpec && hasLen) {
                System.out.println("Password successfully captured.");
                isRegPassValid = true; 
            } else {
                System.out.println(">> Error: Password does not meet complexity requirements.");
            }
        }

        System.out.println("\n--- Registration Complete! ---\n");

        // --- 5. LOGIN PHASE (With Retry Loop) ---
        boolean isLoggedIn = false;
        System.out.println("=== LOGIN TO YOUR ACCOUNT ===");
        
        while (!isLoggedIn) {
            System.out.print("\nEnter Username: ");
            String loginUser = input.nextLine();
            
            System.out.print("Enter Password: ");
            String loginPass = input.nextLine();

            // Check if login matches registration
            if (loginUser.equals(registeredUser) && loginPass.equals(registeredPass)) {
                System.out.println("\nWelcome " + firstName + " " + lastName + ", it is great to see you again.");
                System.out.println("Registered Phone Number: " + registeredPhone);
                isLoggedIn = true; 
            } else {
                System.out.println("\n>> Error: Username or password incorrect. Please try again.");
            }
        }

        input.close();
        System.out.println("\nSession ended. Goodbye!");
    }
}