package org.example.references;

// "Control flow" = how your program decides what to do next:
// - decision making: if, if-else, if-else-if, switch
// - loops: for, while, do-while
// - jumping inside loops: break, continue
public class ControlFlowReference {

    public static void main(String[] args) {

        demonstrateIfStatement();
        demonstrateIfElseStatement();
        demonstrateIfElseIfLadder();

        demonstrateSwitchStatement();

        demonstrateWhileLoop();
        demonstrateDoWhileLoop();
        demonstrateForLoop();

        demonstrateBreakAndContinue();
    }

    // ============================================================
    // 1. BASIC IF STATEMENT
    // ============================================================
    //
    // if (condition) {
    //     // code runs only if condition is true
    // }
    //
    // - The condition is a boolean expression (true or false).
    // - If it's true, the block runs; if false, it is skipped.

    public static void demonstrateIfStatement() {

        int age = 18;

        System.out.println("=== if statement ===");
        System.out.println("age = " + age);

        // Simple decision:
        if (age >= 18) {
            System.out.println("You are an adult (age >= 18).");
        }

        // If the condition is false, nothing inside the block executes.
        int temperature = 10;

        if (temperature > 20) {
            System.out.println("It's warm outside.");
        }

        System.out.println("(The 'It's warm' message does not print because 10 > 20 is false.)");
        System.out.println();
    }

    // ============================================================
    // 2. IF-ELSE STATEMENT
    // ============================================================
    //
    // if (condition) {
    //     // runs when condition is true
    // } else {
    //     // runs when condition is false
    // }
    //
    // - Exactly ONE of the two blocks runs.

    public static void demonstrateIfElseStatement() {

        int temperature = 10;

        System.out.println("=== if-else statement ===");
        System.out.println("temperature = " + temperature);

        if (temperature >= 20) {
            System.out.println("It's warm outside.");
        } else {
            System.out.println("It's cold outside.");
        }

        System.out.println("Exactly one of the messages above will print, depending on the condition.");
        System.out.println();
    }

    // ============================================================
    // 3. IF-ELSE-IF LADDER
    // ============================================================
    //
    // if (condition1) {
    //     // runs if condition1 is true
    // } else if (condition2) {
    //     // runs if condition1 is false AND condition2 is true
    // } else if (condition3) {
    //     // runs if previous conditions are false AND condition3 is true
    // } else {
    //     // runs if none of the conditions above are true
    // }
    //
    // - Conditions are checked from top to bottom.
    // - As soon as one condition is true, its block runs and the rest are skipped.

    public static void demonstrateIfElseIfLadder() {

        int score = 76;

        System.out.println("=== if-else-if ladder ===");
        System.out.println("score = " + score);

        if (score >= 90) {
            System.out.println("Grade: A");
        } else if (score >= 80) {
            System.out.println("Grade: B");
        } else if (score >= 70) {
            System.out.println("Grade: C");
        } else if (score >= 60) {
            System.out.println("Grade: D");
        } else {
            System.out.println("Grade: F");
        }

        System.out.println("Only the first matching condition's block will run.");
        System.out.println();
    }

    // ============================================================
    // 4. SWITCH STATEMENT
    // ============================================================
    //
    // switch (expression) {
    //     case value1:
    //         // code if expression == value1
    //         break;    // exits the switch
    //     case value2:
    //         // code if expression == value2
    //         break;
    //     ...
    //     default:
    //         // code if no case matches
    // }
    //
    // How it works:
    // - Java evaluates the switch expression once.
    // - It compares the result with each case value.
    // - When it finds a match, it runs that case's code.
    // - "break" stops the switch so it doesn't "fall through" to the next case.
    // - "default" runs if no case matched (like an "else").
    //
    // Good for:
    // - Many choices based on the SAME variable (e.g., menu choices, days of week).

    public static void demonstrateSwitchStatement() {

        int dayOfWeek = 3; // Let's say: 1 = Monday, 2 = Tuesday, etc.

        System.out.println("=== switch statement ===");
        System.out.println("dayOfWeek = " + dayOfWeek);

        switch (dayOfWeek) {
            case 1:
                System.out.println("Monday - Start of the week.");
                break;
            case 2:
                System.out.println("Tuesday - Second day.");
                break;
            case 3:
                System.out.println("Wednesday - Midweek.");
                break;
            case 4:
                System.out.println("Thursday - Almost there.");
                break;
            case 5:
                System.out.println("Friday - Weekend is coming!");
                break;
            case 6:
            case 7:
                // You can combine cases if they share the same code.
                System.out.println("Weekend!");
                break;
            default:
                System.out.println("Invalid day of week.");
        }

        System.out.println("Note: 'break' prevents execution from falling into the next case.");
        System.out.println();
    }

    // ============================================================
    // 5. WHILE LOOP
    // ============================================================
    //
    // while (condition) {
    //     // code to repeat
    // }
    //
    // - The condition is checked BEFORE each iteration.
    // - If condition is true -> run the body, then check again.
    // - If condition is false -> skip the body and exit the loop.
    //
    // Common use: when you don't know exactly how many times to repeat,
    // but you know the condition to continue.

    public static void demonstrateWhileLoop() {

        System.out.println("=== while loop ===");

        int count = 1;

        // This will print numbers from 1 to 5.
        while (count <= 5) {
            System.out.println("count = " + count);
            count++; // Very important: change something or you get an infinite loop.
        }

        System.out.println("Loop finished because count <= 5 became false.");
        System.out.println();
    }

    // ============================================================
    // 6. DO-WHILE LOOP
    // ============================================================
    //
    // do {
    //     // code to repeat
    // } while (condition);
    //
    // - The body runs ONCE before the condition is checked.
    // - After running, it checks the condition:
    //   - If true, it repeats.
    //   - If false, it stops.
    //
    // Key difference from while:
    // - while: "check THEN run" (might never run if condition is false at the start).
    // - do-while: "run THEN check" (runs at least once no matter what).

    public static void demonstrateDoWhileLoop() {

        System.out.println("=== do-while loop ===");

        int number = 1;

        do {
            System.out.println("number = " + number);
            number++;
        } while (number <= 3);

        System.out.println("Body of do-while ran at least once before checking the condition.");
        System.out.println();

        // Example where condition is false at the start:
        int value = 10;

        System.out.println("Now a do-while with initial condition false (value > 100):");
        do {
            System.out.println("This prints once even though value > 100 is false.");
        } while (value > 100);

        System.out.println();
    }

    // ============================================================
    // 7. FOR LOOP
    // ============================================================
    //
    // Standard for-loop structure:
    //
    // for (initialization; condition; update) {
    //     // code to repeat
    // }
    //
    // - initialization: runs once at the start (e.g., int i = 0).
    // - condition: checked before each loop; if false, exit.
    // - update: runs after each loop iteration (e.g., i++).
    //
    // Common use: loops where you know how many times you want to repeat.

    public static void demonstrateForLoop() {

        System.out.println("=== for loop ===");

        // Print numbers 1 to 5.
        for (int i = 1; i <= 5; i++) {
            System.out.println("i = " + i);
        }

        System.out.println("The for loop ran with i = 1,2,3,4,5 then stopped when i <= 5 became false.");
        System.out.println();

        // Another example: sum of numbers from 1 to 5.
        int sum = 0;
        for (int i = 1; i <= 5; i++) {
            sum = sum + i; // add i to the running total
        }

        System.out.println("Sum of 1 to 5 using for loop = " + sum);
        System.out.println();
    }

    // ============================================================
    // 8. BREAK AND CONTINUE (INSIDE LOOPS)
    // ============================================================
    //
    // break:
    // - Immediately stops the loop (exits the loop body).
    //
    // continue:
    // - Skips the rest of the current iteration and moves to the next iteration.
    //
    // Good mental model:
    // - break = "I'm done with this loop completely."
    // - continue = "Skip the rest of this round, but keep looping."

    public static void demonstrateBreakAndContinue() {

        System.out.println("=== break in a loop ===");

        // Example: stop the loop early when i reaches 3.
        for (int i = 1; i <= 5; i++) {
            if (i == 3) {
                System.out.println("i == 3, breaking out of the loop.");
                break; // stops the loop entirely
            }
            System.out.println("i = " + i);
        }

        System.out.println();
        System.out.println("=== continue in a loop ===");

        // Example: skip printing the number 3, but keep looping.
        for (int i = 1; i <= 5; i++) {
            if (i == 3) {
                System.out.println("i == 3, skipping this iteration.");
                continue; // goes straight to the next iteration
            }
            System.out.println("i = " + i);
        }

        System.out.println();
        System.out.println("=== break vs continue summary ===");
        System.out.println("break    -> exit the loop COMPLETELY.");
        System.out.println("continue -> SKIP this iteration, but keep looping.");
        System.out.println();
    }
}