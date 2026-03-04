package org.example.demos;

public class ContinueStatement {

    public static void main(String[] args) {
        
        int num = 0;

        // A while loop that continues as long as num is less than 100
        while (num < 100) {         
            // Increment the number
            num++;
            // If the number is even, skip the rest of the loop
            if ((num % 2) == 0) {
                continue;
            }
            // Print the number if it is odd
            System.out.print(num + " ");
        }
        
        // Print a newline character after the loop completes
        System.out.print('\n');
    }
}