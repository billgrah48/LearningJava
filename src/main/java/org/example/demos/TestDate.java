package org.example.demos;

import java.util.Date;

public class TestDate {
    
    public static void main(String[] args) {
        // Create a Date object representing the current time
        Date d = new Date();
        
        // Print the current date and time
        System.out.println(d);
        
        // Print the number of milliseconds since January 1, 1970, 00:00:00 GMT
        System.out.println(d.getTime());
        
        // Set a new date and time using milliseconds since January 1, 1970, 00:00:00 GMT
        d.setTime(999776545);
        
        // Print the updated date and time
        System.out.println(d);
    }
}