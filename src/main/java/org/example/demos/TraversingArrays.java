package org.example.demos;

public class TraversingArrays {

    public static void main(String[] args) {
        // Initialize an array of planet names
        String[] planets = { "Mercury", "Venus", "Mars", "Earth", "Jupiter", 
            "Saturn", "Uranus", "Neptune", "Pluto" };
        
        // Loop through the array using a traditional for loop with index
        for (int i = 0; i < planets.length; i++) {
            System.out.println(planets[i]);
        }
        
        // Loop through the array using an enhanced for-each loop
        for (String planet : planets) {
            System.out.println(planet);
        }
    }
    
}