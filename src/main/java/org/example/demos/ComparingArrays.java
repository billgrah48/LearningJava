package org.example.demos;

import java.util.Arrays;

public class ComparingArrays {

    public static void main(String[] args) {
        
        // Initialize two one-dimensional arrays
        int[] a = {1, 1, 2, 1, 1};
        int[] b = {0, 0, 3, 0, 0};
        
        // Initialize two two-dimensional arrays using the one-dimensional arrays
        int[][] c = {
            {1, 1, 2, 1, 1},
            {0, 0, 3, 0, 0}
        };  
        int[][] d = {
            a,
            b
        };
        
        System.out.print("equals() method: ");
        
        // Use the Arrays.equals() method to compare two-dimensional arrays
        // Note: Arrays.equals() compares reference/address for multidimensional arrays
        if (Arrays.equals(c, d)) {
            System.out.println("Arrays c, d are equal");
        } else {
            System.out.println("Arrays c, d are not equal");
        }
        
        System.out.print("deepEquals() method: ");
        
        // Use the Arrays.deepEquals() method to compare actual content of multidimensional arrays
        if (Arrays.deepEquals(c, d)) {
            System.out.println("Arrays c, d are equal");
        } else {
            System.out.println("Arrays c, d are not equal");
        }            
    }
}