/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.loginsystem;
import java.util.Scanner;
/**
 *
 * @author HP
 */
public class LoginSystem {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Simulated registration data
        String registeredUser = "kyl_1";
        String registeredPass = "Ch@@sec@ke99!";
        String firstName = "kyle";
        String lastName = "chips";
        String registeredPhone = "+27838968976";

        // ---. LOGIN PHASE Loop
        boolean isLoggedIn = false;
        System.out.println("=== LOGIN TO YOUR ACCOUNT ===");
        
        While (!isLoggedIn) {
            System.out.println("\nEnter Username: ");
            String loginUser = input.nextLine();
            
            System.out.println("Enter Password: ");
            String loginPass = input.nextLine();
            
            //Check if login matches registration
            if (loginUser.equals(registeredUser) && loginPass.equals(registeredPass)) {
                System.out.println("\nWelcome " + firstName + " " + lastName +, "it is great to see you agan");
                System.out.println("Registered Phone Number: " + registeredPhone);
                isLoggedIn = true;
            } else {
                System.out.println("\n>>Error: Username or password is incorrect please try again.");
            }
        }
                    
        input.close();
    }
}
        
