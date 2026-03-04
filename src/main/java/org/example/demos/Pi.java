package org.example.demos;/*
 * Find PI to the Nth Digit -
 * Enter a number and have the program generate PI up to that many decimal places.
 * Keep a limit to how far the program will go.
 */

import java.math.BigDecimal;
import java.util.Scanner;

public class Pi {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        // Create BigDecimal objects for the numerator and denominator
        BigDecimal b1 = new BigDecimal(22.0);
        BigDecimal b2 = new BigDecimal(7.0);
        
        System.out.println("To how many decimal places do you want to print PI?");
        
        int n = input.nextInt();
        
        // Check if the requested number of decimal places exceeds the limit
        if(n < 32627)
            // Calculate and print PI to the requested number of decimal places
            System.out.println(b1.divide(b2, n, BigDecimal.ROUND_UP));
        else
            System.out.println("Limit exceeded !!!");
        
        input.close();
    }
}