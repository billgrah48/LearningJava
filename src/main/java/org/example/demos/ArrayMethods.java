package org.example.demos;

import java.util.Arrays;

public class ArrayMethods {

    public static void main(String[] args) {
        // Initialize an array of integers
        int[] a = {5, 2, 4, 3, 1};
        
        // Sort the array in ascending order
        Arrays.sort(a);
        System.out.println(Arrays.toString(a));  // Prints [1, 2, 3, 4, 5]
        
        // Fill the entire array with the value 8
        Arrays.fill(a, 8);
        System.out.println(Arrays.toString(a));  // Prints [8, 8, 8, 8, 8]
        
        // Create a copy of array 'a'
        int[] b = Arrays.copyOf(a, 5);
        
        // Check if array 'a' and 'b' are equal
        if (Arrays.equals(a, b)) {
            System.out.println("Arrays a, b are equal");
        } else {
            System.out.println("Arrays a, b are not equal");
        }
    }
}