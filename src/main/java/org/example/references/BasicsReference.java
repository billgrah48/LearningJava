package org.example.references;

public class BasicsReference {

    public static void main(String[] args) {

        demonstratePrimitiveDataTypes();
        demonstrateStrings();

        demonstrateArithmeticOperators();
        demonstrateUnaryOperators();
        demonstrateAssignmentOperators();
        demonstrateRelationalOperators();
        demonstrateLogicalOperators();
        demonstrateTernaryOperator();
        demonstrateBitwiseOperators();
        demonstrateOperatorPrecedence();
    }

    // ============================================================
    // 1. PRIMITIVE DATA TYPES (8 total)
    // ============================================================
    //
    // Java has exactly 8 primitive types (built-in, simple values).
    //
    // INTEGER (WHOLE NUMBER) TYPES:
    // 1) byte   - 8-bit signed integer
    // 2) short  - 16-bit signed integer
    // 3) int    - 32-bit signed integer (most common for whole numbers)
    // 4) long   - 64-bit signed integer
    //
    // FLOATING-POINT (DECIMAL) TYPES:
    // 5) float  - 32-bit floating point (decimal, single precision)
    // 6) double - 64-bit floating point (decimal, double precision, default)
    //
    // OTHER:
    // 7) char   - 16-bit Unicode character (single character)
    // 8) boolean- logical value (true or false)
    //
    // "Primitive" means:
    // - the variable directly holds the value
    // - not an object, no methods directly on them (except via wrapper classes).
    //   e.g. int -> Integer, double -> Double, etc.

    public static void demonstratePrimitiveDataTypes() {

        // 1) byte: very small whole numbers (8-bit).
        // Typical use: saving memory when you know values are small, or for raw bytes.
        byte smallByte = 100;           // range is roughly -128 to 127

        // 2) short: small whole numbers (16-bit).
        // Often not needed; int is usually fine.
        short smallShort = 30000;       // range is roughly -32,768 to 32,767

        // 3) int: standard whole number type (32-bit).
        // Use this by default when you need integers.
        int age = 30;                   // range is large enough for most cases

        // 4) long: bigger whole numbers (64-bit).
        // Use when int might not be big enough (e.g. world population).
        // NOTE: long literals usually use L at the end so Java knows it's long.
        long population = 8_000_000_000L;

        // 5) float: decimal numbers (32-bit, single precision).
        // Needs an f or F at the end of the literal; otherwise Java treats decimals as double.
        float priceFloat = 19.99f;

        // 6) double: decimal numbers (64-bit, double precision).
        // This is the default for decimals and usually what you use for money in simple examples
        // (in real finance code you often use BigDecimal to avoid precision issues).
        double priceDouble = 19.99;

        // 7) boolean: true or false.
        // Used for conditions, flags, and logic.
        boolean isRaining = false;

        // 8) char: a single character, written with single quotes.
        // Under the hood, it's a 16-bit Unicode value (so it can store more than ASCII).
        char grade = 'A';

        System.out.println("=== Primitive Data Types ===");
        System.out.println("byte smallByte       = " + smallByte);
        System.out.println("short smallShort     = " + smallShort);
        System.out.println("int age              = " + age);
        System.out.println("long population      = " + population);
        System.out.println("float priceFloat     = " + priceFloat);
        System.out.println("double priceDouble   = " + priceDouble);
        System.out.println("boolean isRaining    = " + isRaining);
        System.out.println("char grade           = " + grade);
        System.out.println();
    }

    // ============================================================
    // 2. STRING (REFERENCE TYPE, NOT PRIMITIVE)
    // ============================================================
    //
    // String is a CLASS (reference type), not a primitive.
    // - It represents text like "Hello", "Belfast", etc.
    // - It has many methods: length(), charAt(), substring(), etc.
    //
    // In memory:
    // - the variable holds a reference (a kind of pointer) to a String object.

    public static void demonstrateStrings() {

        String greeting = "Hello";
        String name = "Billy";

        // The + operator is overloaded for Strings: it concatenates (joins) them.
        String combined = greeting + ", " + name + "!";

        // length() tells how many characters are in the String.
        int length = combined.length();

        // charAt(index) returns the character at a given position (0-based index).
        char firstChar = combined.charAt(0);

        System.out.println("=== Strings ===");
        System.out.println("greeting = " + greeting);
        System.out.println("name     = " + name);
        System.out.println("combined = " + combined);
        System.out.println("combined.length()  = " + length);
        System.out.println("combined.charAt(0) = " + firstChar);
        System.out.println();
    }

    // ============================================================
    // 3. ARITHMETIC OPERATORS: + - * / %
    // ============================================================
    //
    // These are basic math operators.
    //
    // + : addition
    // - : subtraction
    // * : multiplication
    // / : division
    // % : remainder (modulo)
    //
    // IMPORTANT: integer division vs decimal division:
    // - int / int -> int (fraction is discarded, not rounded)
    // - double / double (or int / double) -> double (fraction kept)

    public static void demonstrateArithmeticOperators() {

        int a = 10;
        int b = 3;

        // Addition: sums the two numbers.
        int sum = a + b;          // 10 + 3 = 13

        // Subtraction: subtracts b from a.
        int difference = a - b;   // 10 - 3 = 7

        // Multiplication: multiplies the two numbers.
        int product = a * b;      // 10 * 3 = 30

        // Division (integer): divides and discards the remainder.
        int integerQuotient = a / b;   // 10 / 3 = 3 (remainder is 1, but thrown away)

        // Remainder: what is left after dividing.
        // 10 divided by 3 is 3 with remainder 1 -> 10 % 3 == 1
        int remainder = a % b;         // 10 % 3 = 1

        // Decimal division: when at least one operand is double, result is double.
        double x = 10.0;
        double y = 3.0;
        double realQuotient = x / y;   // ≈ 3.3333333

        System.out.println("=== Arithmetic Operators ===");
        System.out.println("a = " + a + ", b = " + b);
        System.out.println("a + b  (addition)        = " + sum);
        System.out.println("a - b  (subtraction)     = " + difference);
        System.out.println("a * b  (multiplication)  = " + product);
        System.out.println("a / b  (int division)    = " + integerQuotient);
        System.out.println("a % b  (remainder)       = " + remainder);
        System.out.println("x / y  (double division) = " + realQuotient);

        // Real-life style example: even vs odd using %.
        int number = 17;
        System.out.println();
        System.out.println("Example: even / odd using %");
        System.out.println("number = " + number);
        System.out.println("number % 2 = " + (number % 2));
        if (number % 2 == 0) {
            System.out.println(number + " is even (remainder 0 when divided by 2)");
        } else {
            System.out.println(number + " is odd (remainder 1 when divided by 2)");
        }
        System.out.println();
    }

    // ============================================================
    // 4. UNARY OPERATORS: + - ++ -- !
    // ============================================================
    //
    // "Unary" means they work on a single value.
    //
    // +   unary plus: usually does nothing, explicitly marks a value as positive.
    // -   unary minus: negates the value (turns 5 into -5, etc.).
    // ++  increment: adds 1 to the variable.
    // --  decrement: subtracts 1 from the variable.
    // !   logical NOT: flips a boolean (true -> false, false -> true).
    //
    // ++ and -- come in two forms:
    // - prefix  (++a): change the value first, then use it.
    // - postfix (a++): use the current value, then change it.

    public static void demonstrateUnaryOperators() {

        int a = 5;

        // Unary plus and minus:
        int positiveA = +a;   // same as a, still 5
        int negativeA = -a;   // -5

        // Prefix increment: ++x
        int x = 10;
        int preIncrement = ++x;
        // Steps:
        // 1) x becomes 11
        // 2) preIncrement gets value 11

        // Postfix increment: y++
        int y = 10;
        int postIncrement = y++;
        // Steps:
        // 1) postIncrement gets value 10
        // 2) y becomes 11

        // Logical NOT flips a boolean.
        boolean flag = false;
        boolean notFlag = !flag; // !false -> true

        System.out.println("=== Unary Operators ===");
        System.out.println("a = " + a + ", +a = " + positiveA + ", -a = " + negativeA);
        System.out.println("x starts at 10, ++x (prefix) = " + preIncrement + ", x now = " + x);
        System.out.println("y starts at 10, y++ (postfix)= " + postIncrement + ", y now = " + y);
        System.out.println("flag = " + flag + ", !flag = " + notFlag);
        System.out.println();
    }

    // ============================================================
    // 5. ASSIGNMENT OPERATORS: =, +=, -=, *=, /=, %=, ...
    // ============================================================
    //
    // Basic assignment:
    // - =   sets the value of a variable.
    //
    // Compound assignment operators are shortcuts.
    // They combine an operation and assignment:
    //
    // a += 5   means  a = a + 5
    // a -= 3   means  a = a - 3
    // a *= 2   means  a = a * 2
    // a /= 4   means  a = a / 4
    // a %= 2   means  a = a % 2
    //
    // There are also compound bitwise assignments (shown later):
    // &=, |=, ^=, <<=, >>=, >>>=.

    public static void demonstrateAssignmentOperators() {

        int a = 10;      // start with 10

        a += 5;          // a = a + 5   -> 15
        a -= 3;          // a = a - 3   -> 12
        a *= 2;          // a = a * 2   -> 24
        a /= 4;          // a = a / 4   -> 6
        a %= 5;          // a = a % 5   -> 1

        System.out.println("=== Assignment Operators ===");
        System.out.println("Final value of a = " + a);
        System.out.println("(after += 5, -= 3, *= 2, /= 4, %= 5 in that order)");
        System.out.println();
    }

    // ============================================================
    // 6. RELATIONAL (COMPARISON) OPERATORS
    // ============================================================
    //
    // These compare two values and return a boolean (true or false).
    //
    // ==   equal to
    // !=   not equal to
    // <    less than
    // >    greater than
    // <=   less than or equal to
    // >=   greater than or equal to
    //
    // Example: checking age conditions, scores, etc.

    public static void demonstrateRelationalOperators() {

        int a = 10;
        int b = 20;

        System.out.println("=== Relational Operators ===");
        System.out.println("a = " + a + ", b = " + b);

        System.out.println("a == b  -> " + (a == b));   // false, 10 is not equal to 20
        System.out.println("a != b  -> " + (a != b));   // true, 10 is not equal to 20
        System.out.println("a < b   -> " + (a < b));    // true, 10 is less than 20
        System.out.println("a > b   -> " + (a > b));    // false, 10 is not greater than 20
        System.out.println("a <= b  -> " + (a <= b));   // true, 10 is less than or equal to 20
        System.out.println("a >= b  -> " + (a >= b));   // false, 10 is not greater than or equal to 20
        System.out.println();
    }

    // ============================================================
    // 7. LOGICAL OPERATORS: &&, ||, !
    // ============================================================
    //
    // These work with booleans (true/false) and allow combining conditions.
    //
    // &&  logical AND:
    //     true && true  -> true
    //     true && false -> false
    //     false && true -> false
    //     false && false-> false
    //     (All must be true for the whole thing to be true.)
    //
    // ||  logical OR:
    //     true || true  -> true
    //     true || false -> true
    //     false || true -> true
    //     false || false-> false
    //     (At least one true makes the whole thing true.)
    //
    // !   logical NOT: flips a single boolean.
    //     !true  -> false
    //     !false -> true
    //
    // These are “short-circuit” operators:
    // - For &&, if the left side is false, Java does not evaluate the right side.
    // - For ||, if the left side is true, Java does not evaluate the right side.

    public static void demonstrateLogicalOperators() {

        boolean hasTicket = true;
        boolean isSober = false;

        // Example scenario:
        // A club requires:
        // - You MUST have a ticket AND
        // - You MUST be sober.
        boolean canEnterClub = hasTicket && isSober;

        // Another scenario:
        // Discount applies if:
        // - You are a student OR
        // - You are over 65.
        boolean isStudent = true;
        boolean isOver65 = false;
        boolean getsDiscount = isStudent || isOver65;

        boolean notSober = !isSober;

        System.out.println("=== Logical Operators ===");
        System.out.println("hasTicket = " + hasTicket);
        System.out.println("isSober   = " + isSober);
        System.out.println("hasTicket && isSober (club entry) = " + canEnterClub);
        System.out.println("isStudent = " + isStudent);
        System.out.println("isOver65  = " + isOver65);
        System.out.println("isStudent || isOver65 (discount)  = " + getsDiscount);
        System.out.println("!isSober                           = " + notSober);
        System.out.println();
    }

    // ============================================================
    // 8. TERNARY OPERATOR: ? :
    // ============================================================
    //
    // This is a compact if-else that chooses between two values.
    //
    // General form:
    // condition ? valueIfTrue : valueIfFalse
    //
    // Read in English:
    // "If condition is true, use valueIfTrue, otherwise use valueIfFalse."
    //
    // The ':' is part of this pattern. It separates the "true" value from the "false" value.

    public static void demonstrateTernaryOperator() {

        int a = 10;
        int b = 20;

        // Example: find the max of two numbers using ternary.
        int max = (a > b) ? a : b;
        // Equivalent verbose version:
        // int max;
        // if (a > b) {
        //     max = a;
        // } else {
        //     max = b;
        // }

        // Example: choose a word based on even/odd.
        String parity = (a % 2 == 0) ? "even" : "odd";
        // If (a % 2 == 0) is true, result is "even", otherwise "odd".

        System.out.println("=== Ternary Operator ===");
        System.out.println("a = " + a + ", b = " + b);
        System.out.println("max = (a > b) ? a : b  -> " + max);
        System.out.println("a is " + parity);
        System.out.println();
    }

    // ============================================================
    // 9. BITWISE OPERATORS: &, |, ^, ~, <<, >>, >>>
    // ============================================================
    //
    // Bitwise operators work on the INDIVIDUAL BITS of integer types
    // (byte, short, int, long).
    //
    // They are more "low level" and used in things like:
    // - performance-critical code,
    // - cryptography,
    // - graphics,
    // - flags/bitmasks, etc.
    //
    // We will use small numbers so binary is easy to see.
    //
    // &  bitwise AND:
    //    1 & 1 -> 1
    //    1 & 0 -> 0
    //    0 & 1 -> 0
    //    0 & 0 -> 0
    //    (1 only if both bits are 1)
    //
    // |  bitwise OR:
    //    1 | 1 -> 1
    //    1 | 0 -> 1
    //    0 | 1 -> 1
    //    0 | 0 -> 0
    //    (1 if at least one bit is 1)
    //
    // ^  bitwise XOR (eXclusive OR):
    //    1 ^ 1 -> 0
    //    1 ^ 0 -> 1
    //    0 ^ 1 -> 1
    //    0 ^ 0 -> 0
    //    (1 if the bits are DIFFERENT, 0 if they are the same)
    //
    // ~  bitwise NOT:
    //    flips every bit: 0 -> 1, 1 -> 0
    //
    // << left shift:
    //    moves bits to the left, filling with zeros.
    //    Often similar to multiplying by 2 for positive numbers.
    //
    // >> right shift (signed):
    //    moves bits to the right, keeping the sign bit.
    //    Often similar to dividing by 2 for positive numbers.
    //
    // >>> unsigned right shift:
    //    moves bits to the right, filling with zeros (ignores sign).

    public static void demonstrateBitwiseOperators() {

        int a = 6;   // 6  in binary:  0000 0110
        int b = 3;   // 3  in binary:  0000 0011

        // & (AND): result bit is 1 only if BOTH bits are 1.
        // 0000 0110
        // 0000 0011
        // --------
        // 0000 0010  -> 2
        int andResult = a & b;

        // | (OR): result bit is 1 if EITHER bit is 1.
        // 0000 0110
        // 0000 0011
        // --------
        // 0000 0111  -> 7
        int orResult  = a | b;

        // ^ (XOR): result bit is 1 if the bits are DIFFERENT.
        // 0000 0110
        // 0000 0011
        // --------
        // 0000 0101  -> 5
        int xorResult = a ^ b;

        // ~ (NOT): flips every bit.
        int notA = ~a; // tricky to read in decimal, but conceptually all bits flipped.

        // Shifts:
        // a = 0000 0110 (6)
        // a << 1 = 0000 1100 (12)
        // a >> 1 = 0000 0011 (3)
        int leftShift  = a << 1;
        int rightShift = a >> 1;

        System.out.println("=== Bitwise Operators ===");
        System.out.println("a = " + a + ", b = " + b);
        System.out.println("a & b  (bitwise AND)      = " + andResult);
        System.out.println("a | b  (bitwise OR)       = " + orResult);
        System.out.println("a ^ b  (bitwise XOR)      = " + xorResult);
        System.out.println("~a     (bitwise NOT)      = " + notA);
        System.out.println("a << 1 (left shift by 1)  = " + leftShift);
        System.out.println("a >> 1 (right shift by 1) = " + rightShift);
        System.out.println();
    }

    // ============================================================
    // 10. OPERATOR PRECEDENCE (WHO RUNS FIRST)
    // ============================================================
    //
    // When an expression contains multiple operators,
    // Java follows a precedence order (who runs first).
    //
    // Simplified from highest to lowest:
    //
    // 1)  ()             parentheses
    // 2)  ++ -- ! + -    (unary operators)
    // 3)  * / %
    // 4)  + -
    // 5)  << >> >>>
    // 6)  < <= > >=
    // 7)  == !=
    // 8)  &
    // 9)  ^
    // 10) |
    // 11) &&
    // 12) ||
    // 13) ?:            (ternary)
    // 14) = += -= ...   (assignments)
    //
    // The main idea:
    // - * / % happen before + and -.
    // - Comparison (like <, >, ==) happens after arithmetic.
    // - Logical AND (&&) happens after comparisons.
    // - Assignment (=, +=, ...) happens last.
    //
    // TIP: If you are ever unsure, use parentheses to make the order explicit.

    public static void demonstrateOperatorPrecedence() {

        int result1 = 10 + 20 * 3;
        // Multiplication happens first: 20 * 3 = 60
        // Then addition: 10 + 60 = 70

        int result2 = (10 + 20) * 3;
        // Parentheses first: 10 + 20 = 30
        // Then multiplication: 30 * 3 = 90

        int a = 5;
        int b = 10;
        int c = 15;

        // Mixed example:
        boolean complex = a + b * 2 < c && b > a;
        // Steps:
        // 1) b * 2 -> 20
        // 2) a + (b * 2) -> 5 + 20 = 25
        // 3) 25 < c (15) -> false
        // 4) b > a -> 10 > 5 -> true
        // 5) false && true -> false

        System.out.println("=== Operator Precedence ===");
        System.out.println("10 + 20 * 3      = " + result1);
        System.out.println("(10 + 20) * 3    = " + result2);
        System.out.println("complex expression (a + b * 2 < c && b > a) = " + complex);
        System.out.println();
    }
}
