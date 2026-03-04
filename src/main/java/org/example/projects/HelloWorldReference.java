package org.example.projects;

import java.util.Scanner;  // Allows us to read user input from the keyboard

public class HelloWorldReference {  // Reference / cheat-sheet class

    // main method = starting point of the programme.
    public static void main(String[] args) {

        // =========================
        // 1. VARIABLES AND PRINTING
        // =========================

        int age = 28;                 // int = whole number (no decimals)
        double heightMetres = 1.70;   // double = decimal number
        String name = "Billy";        // String = text
        boolean isStudent = true;     // boolean = true or false

        System.out.println("=== Basic info ===");
        System.out.println("Name: " + name);          // + joins text and variables together
        System.out.println("Age: " + age);
        System.out.println("Height (m): " + heightMetres);
        System.out.println("Student? " + isStudent);

        printDivider();  // Call a helper method defined later

        // =====================
        // 2. SIMPLE CALCULATION
        // =====================

        int ageNextYear = age + 1;  // add 1 to age

        double weightKg = 58.0;
        // BMI formula: weight / (height * height)
        double bmi = weightKg / (heightMetres * heightMetres);

        System.out.println("Age next year: " + ageNextYear);
        System.out.println("BMI value: " + bmi);

        printDivider();

        // ==========================
        // 3. IF / ELSE (DECISIONS)
        // ==========================

        if (age >= 18) {   // condition must be true or false
            System.out.println("You are an adult.");
        } else {
            System.out.println("You are not an adult.");
        }

        // Use a separate method to get a text description of BMI.
        String bmiCategory = getBmiCategory(bmi);
        System.out.println("BMI category: " + bmiCategory);

        printDivider();

        // ===========
        // 4. FOR LOOP
        // ===========

        // for (start; keep-going-condition; change each time) { body }
        System.out.println("Counting from 1 to 5:");
        for (int i = 1; i <= 5; i++) {
            System.out.println("i is now: " + i);
        }

        printDivider();

        // ============
        // 5. WHILE LOOP
        // ============

        int lives = 3;
        System.out.println("Lives demo:");
        while (lives > 0) {
            System.out.println("Lives left: " + lives);
            lives = lives - 1;   // decrease lives by 1 each time
        }

        printDivider();

        // =======================
        // 6. ARRAY + LOOP TO SUM
        // =======================

        // Array = one variable holding many values of the same type.
        int[] scores = {72, 85, 90, 66, 78};

        int totalScore = 0;  // running total

        for (int i = 0; i < scores.length; i++) {
            // scores[i] means “the element at position i”
            totalScore = totalScore + scores[i];
        }

        double averageScore = (double) totalScore / scores.length;

        System.out.println("Total score: " + totalScore);
        System.out.println("Average score: " + averageScore);

        printDivider();

        // ==========================
        // 7. VERY SMALL BANK EXAMPLE
        // ==========================

        // Create one projects.BankAccountReference object (see separate file).
        BankAccountReference billyAccount = new BankAccountReference("Billy", 200);

        // Do a couple of operations.
        billyAccount.deposit(50);    // should make balance 250
        billyAccount.withdraw(100);  // should make balance 150 (or show error if rule blocks it)

        // Print a simple statement using a method on the object.
        billyAccount.printStatement();

        printDivider();

        // ========================
        // 8. TINY USER INPUT DEMO
        // ========================

        Scanner scanner = new Scanner(System.in);  // Scanner reads from keyboard

        System.out.print("Enter a number and I will double it: ");
        int number = scanner.nextInt();            // waits for user to type a whole number

        int doubled = number * 2;
        System.out.println("Doubled value: " + doubled);

        scanner.close();   // always close a Scanner when finished
    }

    // =========================
    // HELPER METHODS (REUSABLE)
    // =========================

    // This method prints a line of dashes to separate sections.
    public static void printDivider() {
        System.out.println("---------------");
    }

    // Takes a BMI number and returns a text description.
    public static String getBmiCategory(double bmi) {
        if (bmi < 18.5) {
            return "Underweight";
        } else if (bmi < 25.0) {
            return "Healthy weight";
        } else if (bmi < 30.0) {
            return "Overweight";
        } else {
            return "Obese";
        }
    }
}