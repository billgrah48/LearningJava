package org.example.demos;

import java.util.Arrays;

public class AccessingElements2 {

    public static void main(String[] args) {
        // Initialize an array of integers
        int[] vals = { 1, 2, 3 };     
        
        // Double each element in the array
        vals[0] *= 2;
        vals[1] *= 2;
        vals[2] *= 2;
        
        // Print the modified array
        System.out.println(Arrays.toString(vals));    // Prints [2, 4, 6]
    }
}