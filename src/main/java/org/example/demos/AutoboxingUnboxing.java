package org.example.demos;

public class AutoboxingUnboxing {

    public static void main(String[] args) {
        // Autoboxing: converting primitive types to wrapper class objects automatically
        int primitiveInt = 5;
        boolean primitiveBoolean = true;

        // Automatic conversion from int to Integer
        Integer integerWrapper = primitiveInt;
        // Automatic conversion from boolean to Boolean
        Boolean booleanWrapper = primitiveBoolean;

        System.out.println("Autoboxed Integer: " + integerWrapper);
        System.out.println("Autoboxed Boolean: " + booleanWrapper);

        // Unboxing: converting wrapper class objects to primitive types automatically
        integerWrapper = 10;
        booleanWrapper = false;
        
        // Automatic conversion from Integer to int
        int newPrimitiveInt = integerWrapper;
        // Automatic conversion from Boolean to boolean
        boolean newPrimitiveBoolean = booleanWrapper;

        System.out.println("Unboxed int: " + newPrimitiveInt);
        System.out.println("Unboxed boolean: " + newPrimitiveBoolean);
    }
}