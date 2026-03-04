package org.example.demos;

public class LoopDemo {

    public static void main(String[] args) {

        // A simple 'for' loop that iterates 5 times
        // The loop variable 'i' starts at 0 and increments by 1 each iteration
        // The loop continues as long as 'i' is less than 5
        for (int i = 0; i < 5; i++) {
            System.out.println("Simple for loop: i = " + i);
        }
        
        System.out.println("======================");

        // Define an array of integers
        int[] intArr = { 0, 1, 2, 3, 4 }; 
        
        // An enhanced 'for-each' loop that iterates over each element in the array 'intArr'
        // The loop variable 'num' takes on the value of each element in the array
        for (int num : intArr) {
            System.out.println("Enhanced for-each loop: num = " + num);
        }
        
        System.out.println("======================");

        // A 'while' loop that iterates as long as 'i2' is less than 5
        int i2 = 0;
        while (i2 < 5) {
            System.out.println("While loop: i2 = " + i2);
            // Increment 'i2' by 1 after printing
            i2++;
        }
        
        System.out.println("======================");

        // A 'do-while' loop that ensures the loop body executes at least once
        // The loop continues as long as 'i3' is less than 5
        int i3 = 0;
        do {
            System.out.println("Do-While loop: i3 = " + i3);
            // Increment 'i3' by 1 after printing
            i3++;
        } while (i3 < 5);

    }

}