package org.example.demos;

import java.util.*;
import java.text.*;

public class DateDemo {

   public static void main(String args[]) {
      // Create a SimpleDateFormat object to parse dates
      SimpleDateFormat ft = new SimpleDateFormat("yyyy-MM-dd");
      // Use either the first command-line argument or a default date
      String input = args.length == 0 ? "1818-11-11" : args[0];

      System.out.print(input + " Parses as ");
      Date t;
      try {
         // Try to parse the input date
         t = ft.parse(input);
         System.out.println(t);
      } catch (ParseException e) {
         System.out.println("Unparseable using " + ft);
      }
   }
}