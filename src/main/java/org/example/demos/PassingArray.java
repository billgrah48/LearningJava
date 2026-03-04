package org.example.demos;

import java.util.Arrays;

public class PassingArray {

    public static void main(String[] args) {
        // Initialize an array of integers
        int[] a = { 3, 4, 5, 6, 7 };
        // Reverse the array by passing it to the reverseArray method
        int[] r = reverseArray(a);
        System.out.println(Arrays.toString(a));  // Prints the original array: [3, 4, 5, 6, 7]
        System.out.println(Arrays.toString(r));  // Prints the reversed array: [7, 6, 5, 4, 3]
    }
    
    // Method to reverse the elements of an array
    private static int[] reverseArray(int[] b) {
        // Create a new array to hold the reversed elements
        int[] c = new int[b.length];
        // Loop through the original array from end to start and fill the new array
        for (int i = b.length - 1, j = 0; i >= 0; i--, j++) {
            c[j] = b[i];
        }
        // Return the reversed array
        return c;
    }
}