package org.example.demos;

import java.util.Arrays;

public class SearchingArrays {

    public static void main(String[] args) {
        // Initialize an array of planet names
        String[] planets = { "Mercury", "Venus", "Mars", "Earth", "Jupiter", 
            "Saturn", "Uranus", "Neptune", "Pluto" };
        
        // Sort the array of planet names in alphabetical order
        Arrays.sort(planets);
        // The element we want to search for
        String p = "Earth";
        // Perform a binary search on the sorted array to find the element
        int r = Arrays.binarySearch(planets, p);
        String msg;
        
        // If the element is found, print its position
        if (r >= 0) {
            msg = String.format("%s was found at position %d of the "
                    + "sorted array", p, r);
        } else {
            // If the element is not found, print a corresponding message
            msg = p + " was not found";
        }
        // Print the result of the search
        System.out.println(msg);
    }
}