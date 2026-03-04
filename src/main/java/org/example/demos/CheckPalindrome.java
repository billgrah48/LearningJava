package org.example.demos;/*
 * Eden Ghirmai
 * CheckPalindrome.java
 * 
 * Checks if the string entered by the user is a palindrome. 
 * That is, it reads the same forwards as backwards like "racecar"
 */

import java.util.*;

public class CheckPalindrome {
    public static void main(String[] args) {
        // Create a Scanner object to read input from the user
        Scanner in = new Scanner(System.in);
        
        System.out.println("Palindrome Checker");
        System.out.print("What phrase would you like to check? ");
        
        // Read the input phrase from the user
        String original = in.nextLine();
        // Convert the phrase to lowercase to make the check case-insensitive
        String phrase = original.toLowerCase(); 
        
        // Create an empty string to hold the reversed phrase
        String backwards = ""; 
        
        // Loop through the phrase from the end to the beginning
        for (int i = phrase.length() - 1; i >= 0; i--) {
            // Extract each letter and add it to the backwards string
            String letter = phrase.substring(i, i + 1);
            backwards += letter;
        }
        
        // Check if the original phrase (in lowercase) is equal to the reversed phrase
        if (phrase.equals(backwards)) {
            System.out.println(original + " is a palindrome!");
        } else {
            System.out.println(original + " is not a palindrome!");            
        }

        // Close the scanner to prevent resource leaks
        in.close();
    }
}