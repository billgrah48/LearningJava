package org.example.demos;

import java.util.Scanner;

public class MultipleBranches {

    public static void main(String[] args) {
        
        // Prompt the user to enter an integer
        System.out.print("Enter an integer:");
        Scanner sc = new Scanner(System.in);
        
        // Read the integer input from the user
        int num = sc.nextInt();

        // Check if the number is less than 0
        if (num < 0) {       
            System.out.println("The integer is negative");
        } 
        // Check if the number is 0
        else if (num == 0) {           
            System.out.println("The integer equals to zero");            
        } 
        // If the number is neither less than 0 nor 0, it must be positive
        else {          
            System.out.println("The integer is positive");
        }
        
        // Close the scanner to prevent resource leaks
        sc.close();
    }
}