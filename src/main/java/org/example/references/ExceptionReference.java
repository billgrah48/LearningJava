package org.example.references;

// Covers:
// - What an exception is
// - try / catch
// - finally
// - throw and throws (basic idea)
public class ExceptionReference {

    public static void main(String[] args) {

        demonstrateWhatIsException();
        demonstrateTryCatch();
        demonstrateMultipleCatch();
        demonstrateFinally();
        demonstrateThrowBasic();
    }

    // ============================================================
    // 1. WHAT IS AN EXCEPTION?
    // ============================================================
    //
    // An EXCEPTION is an object that represents an error or unexpected situation
    // that happens while the program is running.
    //
    // Example situations:
    // - Divide by zero
    // - Access an array index that does not exist
    // - File not found
    //
    // If an exception is not handled, the program will stop with a stack trace.

    public static void demonstrateWhatIsException() {

        System.out.println("=== What is an exception? ===");
        System.out.println("An exception is an object that represents a problem at runtime.");
        System.out.println("If unhandled, it stops the program and prints a stack trace.");
        System.out.println();
    }

    // ============================================================
    // 2. TRY / CATCH
    // ============================================================
    //
    // Basic pattern:
    //
    // try {
    //     // code that MIGHT throw an exception
    // } catch (ExceptionType e) {
    //     // code to handle the exception
    // }
    //
    // Flow:
    // - Java runs the code in the try block.
    // - If no exception occurs, catch is skipped.
    // - If an exception of type ExceptionType happens, Java jumps to catch.
    // - Inside catch, e is the exception object (contains message, stack trace, etc.).

    public static void demonstrateTryCatch() {

        System.out.println("=== try / catch ===");

        try {
            int a = 10;
            int b = 0;

            // This line WILL throw ArithmeticException (divide by zero).
            int result = a / b;

            System.out.println("Result = " + result); // this line will not execute
        } catch (ArithmeticException e) {
            System.out.println("Caught ArithmeticException: " + e.getMessage());
        }

        System.out.println("Program continues after catch.");
        System.out.println();
    }

    // ============================================================
    // 3. MULTIPLE CATCH BLOCKS
    // ============================================================
    //
    // You can catch different types of exceptions with different catch blocks.
    //
    // try {
    //     // code
    // } catch (ArrayIndexOutOfBoundsException e) {
    //     // handle array index error
    // } catch (NumberFormatException e) {
    //     // handle invalid number format
    // } catch (Exception e) {
    //     // catch any other exception
    // }
    //
    // The first matching catch block is used.

    public static void demonstrateMultipleCatch() {

        System.out.println("=== multiple catch blocks ===");

        String[] numbers = { "10", "20", "abc" };

        for (int i = 0; i < numbers.length + 1; i++) {
            try {
                // This might throw ArrayIndexOutOfBoundsException when i is too big.
                String value = numbers[i];
                // This might throw NumberFormatException if the string is not a valid number.
                int parsed = Integer.parseInt(value);
                System.out.println("Parsed value = " + parsed);
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Caught ArrayIndexOutOfBoundsException (i = " + i + ")");
            } catch (NumberFormatException e) {
                System.out.println("Caught NumberFormatException: cannot parse '" + numbers[i - 1] + "' as int");
            }
        }

        System.out.println();
    }

    // ============================================================
    // 4. FINALLY BLOCK
    // ============================================================
    //
    // try {
    //     // code
    // } catch (SomeException e) {
    //     // handle exception
    // } finally {
    //     // code that ALWAYS runs (almost always)
    // }
    //
    // The finally block:
    // - Runs whether an exception happened or not (except in very rare cases like System.exit).
    // - Often used to close resources (files, database connections, etc.).
    //
    // Order if exception occurs:
    // - try starts
    // - exception occurs
    // - catch runs
    // - finally runs
    //
    // Order if no exception:
    // - try runs fully
    // - catch skipped
    // - finally runs

    public static void demonstrateFinally() {

        System.out.println("=== finally block ===");

        try {
            System.out.println("In try: about to divide by zero.");
            int x = 10 / 0; // will throw ArithmeticException
            System.out.println("This line will not run.");
        } catch (ArithmeticException e) {
            System.out.println("In catch: handled ArithmeticException.");
        } finally {
            System.out.println("In finally: this runs whether or not there was an exception.");
        }

        System.out.println();
    }

    // ============================================================
    // 5. THROW AND THROWS (BASIC IDEA)
    // ============================================================
    //
    // throw:
    // - used inside code to explicitly create and throw an exception.
    //
    // Example:
    // if (amount < 0) {
    //     throw new IllegalArgumentException("Amount must be positive");
    // }
    //
    // throws:
    // - used in a method declaration to say "this method might throw X".
    // - the caller must handle (try/catch) or also declare throws.
    //
    // public void myMethod() throws IOException {
    //     // code that might throw IOException
    // }
    //
    // For beginners, the key is:
    // - use throw when you want to signal an error from inside your method.
    // - use throws to say "I do not handle it here; the caller must handle it".

    public static void demonstrateThrowBasic() {

        System.out.println("=== throw (basic) ===");

        try {
            depositMoney(-50);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught IllegalArgumentException: " + e.getMessage());
        }

        System.out.println();
    }

    // Example method that uses throw.
    public static void depositMoney(double amount) {
        if (amount <= 0) {
            // We create a new IllegalArgumentException and throw it.
            throw new IllegalArgumentException("Deposit amount must be positive.");
        }
        System.out.println("Deposited " + amount + " successfully.");
    }
}