package org.example.demos;

public class TwoDimensions {

    public static void main(String[] args) {
        
        // Initialize a two-dimensional array
        int[][] twodim = new int[][] { {1, 2, 3}, {1, 2, 3} };

        // Get the dimensions of the two-dimensional array
        int d1 = twodim.length;
        int d2 = twodim[0].length;

        // Loop through the two-dimensional array and print each element
        for (int i = 0; i < d1; i++) {
            for (int j = 0; j < d2; j++) {
                System.out.println(twodim[i][j]);
            }
        }
    }
}