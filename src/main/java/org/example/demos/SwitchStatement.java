package org.example.demos;

import java.util.Scanner;

public class SwitchStatement {

    public static void main(String[] args) {
        
        // Prompt the user to enter a domain
        System.out.print("Enter a domain:");
        Scanner sc = new Scanner(System.in);
        
        // Read the input from the user
        String domain = sc.nextLine();
        
        // Trim whitespace and convert to lowercase for consistent case handling
        domain = domain.trim().toLowerCase();

        // Use switch statement to match the domain
        switch (domain) {
            case "co.uk":
                System.out.println("United Kingdom");
                break;
                
            case "ie":
                System.out.println("Ireland");
                break;
                
            case "us":
                System.out.println("United States");
                break;

            case "de":
                System.out.println("Germany");
                break;

            case "sk":
                System.out.println("Slovakia");
                break;

            case "hu":
                System.out.println("Hungary");
                break;

            default:
                // Handle cases where the domain does not match any of the cases
                System.out.println("Unknown");
                break;
        }
        
        // Close the scanner to prevent resource leaks
        sc.close();
    }
}