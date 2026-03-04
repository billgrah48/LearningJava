package org.example.references;

// This file covers:
// - What an array is, how to create one, and how to loop it
// - The enhanced for-loop (for-each)
// - What an ArrayList is, how to create one, and the most common methods
//   (add, get, set, remove, size, contains, clear)
import java.util.ArrayList;

public class ArrayReference {

    public static void main(String[] args) {

        demonstrateBasicArray();
        demonstrateArrayLooping();
        demonstrateEnhancedForLoop();

        demonstrateArrayListBasics();
        demonstrateArrayListCommonMethods();
    }

    // ============================================================
    // 1. BASIC ARRAY
    // ============================================================
    //
    // An ARRAY:
    // - is a fixed-size sequence of elements of the SAME type.
    // - has a length that does not change after creation.
    // - uses zero-based indexing: first element is index 0, last is length - 1.
    //
    // Syntax examples:
    // int[] numbers = new int[5];               // array of 5 ints (all start as 0)
    // int[] values = { 10, 20, 30 };           // array with initial values
    // String[] names = new String[3];          // array of 3 Strings (all start as null)
    //
    // Access:
    // numbers[0], numbers[1], ..., numbers[n-1]
    //
    // IMPORTANT:
    // - Accessing an invalid index (like numbers[5] in an array of length 5)
    //   causes ArrayIndexOutOfBoundsException at runtime.

    public static void demonstrateBasicArray() {

        System.out.println("=== Basic array ===");

        // Create an array of 5 integers.
        int[] numbers = new int[5]; // all elements start at 0 by default

        // Assign values by index.
        numbers[0] = 10;
        numbers[1] = 20;
        numbers[2] = 30;
        numbers[3] = 40;
        numbers[4] = 50;

        // Read values by index.
        System.out.println("numbers[0] = " + numbers[0]);
        System.out.println("numbers[1] = " + numbers[1]);
        System.out.println("numbers[2] = " + numbers[2]);
        System.out.println("numbers[3] = " + numbers[3]);
        System.out.println("numbers[4] = " + numbers[4]);

        // Show the length of the array.
        System.out.println("numbers.length = " + numbers.length);

        // Create an array with initializer syntax.
        String[] fruits = { "Apple", "Banana", "Cherry" };
        System.out.println("fruits[0] = " + fruits[0]);
        System.out.println("fruits[1] = " + fruits[1]);
        System.out.println("fruits[2] = " + fruits[2]);
        System.out.println("fruits.length = " + fruits.length);

        System.out.println();
    }

    // ============================================================
    // 2. LOOPING THROUGH AN ARRAY WITH A FOR LOOP
    // ============================================================
    //
    // Standard for loop pattern with arrays:
    //
    // for (int i = 0; i < array.length; i++) {
    //     // use array[i]
    // }
    //
    // - i starts at 0 (first index).
    // - loop continues while i < array.length.
    // - each iteration, i++ moves to the next index.

    public static void demonstrateArrayLooping() {

        System.out.println("=== Looping through an array with for ===");

        String[] names = { "Alice", "Bob", "Charlie" };

        for (int i = 0; i < names.length; i++) {
            System.out.println("Index " + i + " holds: " + names[i]);
        }

        System.out.println();
    }

    // ============================================================
    // 3. ENHANCED FOR-LOOP (FOR-EACH) FOR ARRAYS
    // ============================================================
    //
    // Enhanced for-loop (for-each) syntax:
    //
    // for (Type element : array) {
    //     // use element
    // }
    //
    // Read it as:
    // - "for each element of type Type IN the array"
    // - The colon (:) is read as "in".
    //
    // Example:
    // for (String fruit : fruits) {
    //     System.out.println(fruit);
    // }
    //
    // Pros:
    // - Simpler, more readable when you just need to read each element.
    //
    // Cons:
    // - You do not have direct access to the index (0, 1, 2, ...).
    // - You cannot change which element you're on (no i++ to control).

    public static void demonstrateEnhancedForLoop() {

        System.out.println("=== Enhanced for-loop (for-each) ===");

        int[] scores = { 90, 85, 70 };

        // Standard for:
        System.out.println("Using regular for loop:");
        for (int i = 0; i < scores.length; i++) {
            System.out.println("scores[" + i + "] = " + scores[i]);
        }

        // For-each:
        System.out.println("Using enhanced for (for-each):");
        for (int score : scores) {
            System.out.println("score = " + score);
        }

        System.out.println("Note: for-each is great for reading all elements quickly.");
        System.out.println();
    }

    // ============================================================
    // 4. ARRAYLIST BASICS
    // ============================================================
    //
    // Problem with arrays:
    // - size is fixed once created; you cannot easily add/remove elements.
    //
    // ArrayList:
    // - a resizable, ordered list of elements.
    // - part of the Java Collections Framework.
    // - type: ArrayList<Type> (e.g., ArrayList<String>, ArrayList<Integer>)
    //
    // You need to import java.util.ArrayList to use it.
    //
    // Common operations:
    // - add(element)       -> add an element to the end
    // - get(index)         -> read element at index
    // - set(index, value)  -> replace element at index
    // - remove(index)      -> remove element at index
    // - size()             -> how many elements
    // - contains(element)  -> check if element exists
    // - clear()            -> remove all elements

    public static void demonstrateArrayListBasics() {

        System.out.println("=== ArrayList basics ===");

        // Create an ArrayList of Strings.
        ArrayList<String> fruits = new ArrayList<>();

        // Add elements.
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Cherry");

        // Print the whole list (ArrayList has a toString implementation).
        System.out.println("Fruits list: " + fruits);

        // Read elements by index.
        System.out.println("fruits.get(0) = " + fruits.get(0));
        System.out.println("fruits.get(1) = " + fruits.get(1));
        System.out.println("fruits.get(2) = " + fruits.get(2));

        // Show size.
        System.out.println("fruits.size() = " + fruits.size());

        System.out.println();
    }

    // ============================================================
    // 5. ARRAYLIST COMMON METHODS IN DETAIL
    // ============================================================
    //
    // add(element):
    // - Adds the element to the end of the list.
    //
    // add(index, element):
    // - Inserts the element at a specific position, shifting others to the right.
    //
    // get(index):
    // - Returns the element at that index.
    //
    // set(index, element):
    // - Replaces the element at that index with a new value.
    //
    // remove(index) or remove(object):
    // - remove(index) removes the element at that index.
    // - remove(object) removes the first matching object (if any).
    //
    // size():
    // - Returns the number of elements currently in the list.
    //
    // contains(object):
    // - Returns true if the list has that element (uses equals to check).
    //
    // clear():
    // - Removes all elements; list becomes empty.

    public static void demonstrateArrayListCommonMethods() {

        System.out.println("=== ArrayList common methods ===");

        ArrayList<String> fruits = new ArrayList<>();

        // ----- add -----
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Cherry");
        System.out.println("After add: " + fruits);

        // Insert "Orange" at index 1.
        fruits.add(1, "Orange");
        System.out.println("After add(1, \"Orange\"): " + fruits);

        // ----- get -----
        String first = fruits.get(0);
        System.out.println("fruits.get(0) = " + first);

        // ----- set -----
        // Change the element at index 2 to "Blueberry".
        fruits.set(2, "Blueberry");
        System.out.println("After set(2, \"Blueberry\"): " + fruits);

        // ----- size -----
        int size = fruits.size();
        System.out.println("fruits.size() = " + size);

        // ----- contains -----
        boolean hasApple = fruits.contains("Apple");
        boolean hasMango = fruits.contains("Mango");
        System.out.println("fruits.contains(\"Apple\") = " + hasApple);
        System.out.println("fruits.contains(\"Mango\") = " + hasMango);

        // ----- remove by index -----
        // Remove element at index 1 ("Orange").
        fruits.remove(1);
        System.out.println("After remove(1): " + fruits);

        // ----- remove by object -----
        // Remove the first occurrence of "Apple".
        fruits.remove("Apple");
        System.out.println("After remove(\"Apple\"): " + fruits);

        // ----- loop through ArrayList -----
        System.out.println("Looping with standard for loop:");
        for (int i = 0; i < fruits.size(); i++) {
            System.out.println("Index " + i + " -> " + fruits.get(i));
        }

        System.out.println("Looping with enhanced for (for-each):");
        for (String fruit : fruits) {
            System.out.println("fruit = " + fruit);
        }

        // ----- clear -----
        fruits.clear();
        System.out.println("After clear(): " + fruits);
        System.out.println("fruits.size() after clear = " + fruits.size());

        System.out.println();
    }
}