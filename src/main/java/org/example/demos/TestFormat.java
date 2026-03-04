package org.example.demos;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TestFormat {

    public static void main(String[] args) throws ParseException {
        // Create a SimpleDateFormat object with a specific pattern
        SimpleDateFormat sdf = new SimpleDateFormat("dd-M-yyyy hh:mm:ss");
        String dateInString = "22-01-2015 10:15:55";
        
        try {
            // Parse the string into a Date object
            Date date = sdf.parse(dateInString);
            // Format the Date object back into a string and print it
            System.out.println(sdf.format(date));
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }
}