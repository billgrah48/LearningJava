package org.example.demos;

import java.util.Random;

public class IfStatement {

    public static void main(String[] args) {
        
        // Create a Random object to generate random numbers
        Random r = new Random();
        // Generate a random integer
        int num = r.nextInt();

        // Check if the random number is positive
        if (num > 0) {
            // Print a message if the number is positive
            System.out.println("The number is positive");
        }
        // Note: No else or else if branch here, but it can be added if needed
    }
}