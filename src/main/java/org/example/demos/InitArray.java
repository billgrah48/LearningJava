package org.example.demos;

import java.util.Arrays;

public class InitArray {

    public static void main(String[] args) {
        // Create an array of integers with 5 elements
        int[] a = new int[5];
        
        // Initialize each element of the array
        a[0] = 1;
        a[1] = 2;
        a[2] = 3;
        a[3] = 4;
        a[4] = 5;
        
        // Print the initialized array
        System.out.println(Arrays.toString(a));  // Prints [1, 2, 3, 4, 5]
    }
}