package org.example.demos;

import java.util.Random;

public class BreakStatement {

    public static void main(String[] args) {
        
        // Create a Random object to generate random numbers
        Random random = new Random();

        // An infinite loop that keeps generating random numbers
        while (true) {
            
            // Generate a random integer between 0 and 29
            int num = random.nextInt(30);
            System.out.print(num + " ");

            // If the random number is 22, break the loop
            if (num == 22) {
                break;
            }
        }

        // Print a newline character after exiting the loop
        System.out.print('\n');
    }
}