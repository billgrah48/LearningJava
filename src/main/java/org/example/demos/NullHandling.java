package org.example.demos;

public class NullHandling {

    public static void main(String[] args) {
        // Initializing wrapper class objects which can be null
        Integer integerWrapper = null;
        Boolean booleanWrapper = null;

        // Initializing primitive types (cannot be null)
        int primitiveInt;
        boolean primitiveBoolean;

        // Checking for nulls before using wrapper objects
        if (integerWrapper != null) {
            // Perform some operation
            int value = integerWrapper;
            System.out.println("Integer value: " + value);
        } else {
            System.out.println("Integer is null");
        }

        if (booleanWrapper != null) {
            // Perform some operation
            boolean value = booleanWrapper;
            System.out.println("Boolean value: " + value);
        } else {
            System.out.println("Boolean is null");
        }
        
        // Uncommenting these lines will cause a NullPointerException
        // primitiveInt = integerWrapper; 
        // primitiveBoolean = booleanWrapper;

        // Correct way to handle nulls with wrappers
        integerWrapper = 10;  // Assigning a value to the Integer object
        booleanWrapper = true;  // Assigning a value to the Boolean object

        // Now assigning to primitives is safe
        primitiveInt = integerWrapper;
        primitiveBoolean = booleanWrapper;

        System.out.println("Primitive int value: " + primitiveInt);
        System.out.println("Primitive boolean value: " + primitiveBoolean);
    }
}