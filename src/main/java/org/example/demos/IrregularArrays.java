package org.example.demos;

public class IrregularArrays {

    public static void main(String[] args) {
        
        // Initialize an irregular (jagged) array
        int[][] ir = new int[][] {
            {1, 2},
            {1, 2, 3},
            {1, 2, 3, 4}
        };

        // Loop through the irregular array and print each element
        for (int[] a : ir) {
            for (int e : a) {
                System.out.print(e + " ");
            }
        }

        // Print a newline character after traversing the array
        System.out.print('\n');
    }
}