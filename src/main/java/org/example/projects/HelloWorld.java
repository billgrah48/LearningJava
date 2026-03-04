package org.example.projects;

import java.util.Scanner; //Import the Scanner class from the java.util package
import java.util.ArrayList;  // Allows use OF ArrayList (a growable list)
// Scanner is a Java **class** that can read user input,
// for example from the keyboard (System.in = standard input).

public class HelloWorld { // public = this class is visible to other code
    // class = a blueprint, every java program lives inside a class
    // projects.HelloWorld is name of class must match filename
    public static void main(String[] args) { // public JVM can call from outside the class
        /*
        static = belongs to the class itself, not to an object of the class
        void = the method does not return a value
        main = name of the method
        (String[] args) =  this method takes one parameter named args, which is an array of Strings
        */

        // 1. Profile, variables and basic output.
        // See runProfileDemo() below for full notes and comments.
        runProfileDemo();

        // 2. Booleans and control flow (if/else, BMI, age checks).
        // See runControlFlowDemo() below for full notes.
        runControlFlowDemo();

        // 3. Loop fundamentals: for, while, and loop + condition patterns.
        // See runLoopDemo() below for full notes.
        runLoopDemo();

        // 4. Arrays and average score calculation.
        // See runScoresDemo() below for full notes.
        runScoresDemo();

        // 5. Simple transaction processing with arrays of deposits/withdrawals.
        // See runTransactionDemo() below for full notes.
        runTransactionDemo();

        // 6. projects.BankAccount objects, interactive menu, and account summary.
        // See runBankObjectDemo() and runBankMenu() below for full notes.
        runBankObjectDemo();

        runPrimeChecker();

//--------------------------------------------------------------------------------------------------------------------------------



    }// End of main
//--------------------------------------------------------------------------------------------------------------------------------

    /* Methods: A named block of code. Can take inputs (parameters). Can optionally return an output (a result).
     * 'main' is a method and ends above this comment.
     * Methods are how you break a big problem into small, testable pieces.
     * Each method should usually do one thing well – this is part of clean code.
     * Separated calculation from presentation
     * Methods decide what the answer is. main decides how to print it
     * Created reusable business‑logic methods you could call from anywhere (later, from a GUI, a web API, or tests)*/

    // Simple method that prints a line
    //public - visible from anywhere, static - belongs to the class so main can call it without creating an object
    //void - returns nothing, printDivider - method name
    public static void printDivider() {
        System.out.println("---------------");
    }

    // Demo 1: Variables and basic printing.
    // Contains your original profile, age, BMI setup and comments.
    public static void runProfileDemo() {

        System.out.println("Hello, Java!");
        System.out.println("This is my first Java lesson");
    /*
    System = A built‑in Java class that gives you access to system‑level features
    out = A special static field inside System representing the standard output stream
    println() = A method that prints what you pass in and moves to a new line
    {} = mark blocks of code
    After public class projects.HelloWorld { → everything up to the matching } belongs to the class
    After public static void main(String[] args) { → everything up to its matching } belongs to the main method.
    */

        int age = 28; // Stores whole numbers, primitive data type; int = the type of data, age = name of box, = 17 = value
        double heightMetres = 1.70; // Store decimal numbers, primitive data type
        double weightKg = 58.0;
        boolean isStudent = true; // true or false, primitive data type
        char grade = 'A'; // Single character, primitive data type
        String name = "Billy"; // text/sequence of chars, class type
        int score; //declares 'score'
        score = 90; // assigns value '90' to variable 'score' so it is two lines

        System.out.println("Name: " + name); //Using variables in println with + glues text and values together
        System.out.println("Age: " + age);
        System.out.println("Height (m): " + heightMetres);
        System.out.println("Wight (kg) " + weightKg);
        System.out.println("Is a Student?: " + isStudent);
        System.out.println("Grade: " + grade);
        System.out.println("Your score is: " + score);

        int ageNextYear = age + 1; //age + 1 and age + 10 use the + operator on int
        int ageInTenYears = age + 10;
        //Using double lets you keep decimal places in the result
        double bmi = weightKg / (heightMetres * heightMetres); //58.0 / (1.7 * 1.7)  is the standard BMI formula in metric units

        System.out.println("Age next year: " + ageNextYear);
        System.out.println("Age in 10 years: " + ageInTenYears);
        System.out.println("BMI: " + bmi);

        printDivider();
    }

    // Demo 2: Booleans and control flow (if/else, logical operators, BMI and age checks).
// Contains your original control-flow comments and examples.
    public static void runControlFlowDemo() {

        int age = 28;
        double heightMetres = 1.70;
        double weightKg = 58.0;
        double bmi = weightKg / (heightMetres * heightMetres);
        int score = 90;

    /*Boolean & Control Flows
    Control flow means: "the order in which the computer executes statements in your code."
    By default, Java runs top to bottom — but if/else lets you branch the flow depending on conditions
    Boolean = simplest data type - true or false, used to represent state - on or off */

        boolean isEmployed = false;
        boolean hasPassedAz900 = true;
        boolean likesCoding = true;
        System.out.println("Employed? " + isEmployed + " Passed AZ900? " + hasPassedAz900 + " Like coding? " + likesCoding);

    /*Comparison Operators - How to produce a boolean
     * These expressions evaluate to either true or false
     * age > 18        true
       age < 18        false
       age == 20       true  (double equals = comparison, whereas one equals = assignment)
       age != 20       false (not equal)
       age >= 18       true  (greater than OR equal to)
       age <= 19       false (less than OR equal to) */

        // if / else statements - branching control flow
        if (age >=18){            //condition inside the () must produce true or false. If true the first block runs
            System.out.println("You are an adult.");
        }
        else{                    // If false the 'else' block runs
            System.out.println("You are not an adult.");
        }

        printDivider();

        // When there are more than two possible outcomes you 'chain else if' statements
        // Java will check each condition top to bottom and stops at the first one that is true, skipping the rest
        // Developers call a set of if/else rules a decision tree or business logic layer

        if (score >= 70){
            System.out.println("Distinction");
        }
        else if(score >= 50){
            System.out.println("Pass");
        }
        else if(score >= 40){
            System.out.println("Borderline");
        }
        else {
            System.out.println("Fail");
        }

        printDivider();

    /* Logical Operators - combining conditions
     * Sometimes one condition isn't enough
     * &&    AND — both must be true    age > 18 && hasID == true
       ||    OR — at least one must be true isStudent || isEmployed
        !    NOT — flips true to false  !isLoggedIn*/

        boolean hasID = true;

        if (age >= 18 && hasID) {
            System.out.println("Entry permitted.");
        } else {
            System.out.println("Entry denied.");
        }

        printDivider();

        // BMI classifier - control flow branching
        if (bmi < 18.5) {
            System.out.println("BMI category: Underweight");
        } else if (bmi < 25.0) {
            System.out.println("BMI category: Healthy weight");
        } else if (bmi < 30.0) {
            System.out.println("BMI category: Overweight");
        } else {
            System.out.println("BMI category: Obese");
        }

        //Age Checker
        if (age >= 18) {
            System.out.println("You are legally an adult in the UK.");
        } else if (age >= 16) {
            System.out.println("You are 16 or 17 - almost there!");
        } else {
            System.out.println("You are under 16.");
        }

        printDivider();
    }

    // Demo 3: Loop fundamentals (for, while, loop + condition, years).
// Contains your original loop explanations and examples.
    public static void runLoopDemo() {

    /* Loops exist so you do not need to copy-paste the same code over and over again
     * A loop lets you repeat a block n times or repeat while a condition is true
     * 'for' loop = "repeat x times"
     * for (initialisation; condition; update) {
            // code to repeat
       }*/
        for (int i = 1; i <= 5; i++) { //int i = 1; → start value (developers call i a loop counter or index).
            System.out.println("Count: " + i);// i <= 5; → loop continues while this is true.
        } //i++ → update step each time round (here: add 1). When i becomes 6, i <= 5 is false, so the loop stops.

        printDivider();

        // 'while' loop = repeat until this changes -
        int lives = 3;

    /* This loops while lives > 0 is true. When lives hits 0, the condition becomes false and it stops.
       Developers often use:
       for when they know how many times to repeat.
       while when they know the stopping condition, not the exact count.*/
        while (lives > 0) {
            System.out.println("Lives left: " + lives);
            lives--;  // decrease lives by 1
        }

        printDivider();

        // For loop demo: print numbers 1 to 10
        for (int i = 1; i <= 10; i++) {
            System.out.println("Loop i is now: " + i);
        }

        printDivider();

    /*Loop + condition (classic pattern)
     * Combine a loop with if to get conditional logic repeated – this is standard “real” control flow.
       This pattern (loop + if) is a building block for things like scanning logs, filtering tickets, etc.
     */

        // For loop with condition: even numbers from 1 to 20
        for (int number = 1; number <= 20; number++) {
            if (number % 2 == 0) { //% is the modulus operator → “remainder after division”.
                //number % 2 == 0 is true only for even numbers (divisible by 2).
                System.out.println("Even number: " + number);
            }
        }

        printDivider();

        //Task: Print all years from my birth year to current year
        int birthYear = 1997;
        int currentYear = 2026;
        //  Initialisation - runs once; Condition - checked before every iteration; If true the loop body runs, if false it stops; Update - runs after each iteration
        //  for ( start ; keep‑going‑check ; step‑each‑time ) { body }
        for(int year = birthYear; year<= currentYear; year++){ //putting a semicolon after for () as it would end the loop there
            System.out.println("Year: " + year);
        }

        printDivider();
    }

    // Demo 4: Arrays and average score calculation.
// Contains your original array + average example and comments.
    public static void runScoresDemo() {

        /*Arrays  - In java is a single variable that can store multiple values of the same type
         * The values are stored in order and each one has a numbered position called an index which start at 0 not 1
         * int[] scores = {72, 85, 90, 66, 78};
         *         Index:  0   1   2   3   4*/

        //Task: Summing scores with a loop + Array
        // Array of exam scores (all int values, stored in order)
        int[] scores = {72, 85, 90, 66, 78};

        // Variable to hold running total of all scores
        int totalScore = 0;

        // For loop to go through each score in the array
        // i = index (position) in the array, from 0 up to scores.length - 1
        for (int i = 0; i < scores.length; i++) { // .length is a built-in array property that gives number of elements
            totalScore = totalScore + scores[i];   // add current score to total
            // shorthand developers use: totalScore += scores[i];
        }

        // Cast to double so we get a decimal result when dividing
        double averageScore = (double) totalScore / scores.length;

        printDivider();
        System.out.println("Total score: " + totalScore);
        System.out.println("Average score: " + averageScore);

        printDivider();
    }

    // Demo 5: Simple transaction processing with arrays of deposits/withdrawals
    // Helper method that contains the simple transaction processing example.
    public static void runTransactionDemo() {

        //Simple transaction processing example
    /*Iterate over arrays of credit and debit transactions, applying each one to a running balance using a for loop
    and the array length property, then output the final account balance.*/
        // Deposits and withdrawals as arrays of int amounts
        int[] deposits = {100, 50, 25}; // Deposits made of £100, £50, £25
        int[] withdrawals = {40, 10}; // withdrawls made of £40, £10

        int balance = 0; //bank account starts at £0

        // Apply each deposit
        for (int i = 0; i < deposits.length; i++) { //keep looping while I is less than the number of elements, after each iteration, increase i by 1
            balance += deposits[i]; //balance = balance + deposits[i]
        }

        // Apply each withdrawal
        for (int i = 0; i < withdrawals.length; i++) {
            balance -= withdrawals[i]; // same as balance = balance - withdrawals[i]
        }
        printDivider();
        System.out.println("Final balance: £" + balance);
    }

    // Demo 6: projects.BankAccount objects, summary, and interactive menu.
// Contains your original projects.BankAccount object demo comments.
    public static void runBankObjectDemo() {

        //--------------------------------------------------------------------------------------------------------------------------------
        // --- projects.BankAccount object demo ---
        printDivider();
        System.out.println("Bank section below");
        printDivider();
        System.out.println("projects.BankAccount object demo");

        // Create three accounts (objects) from the projects.BankAccount class
        BankAccount billyAccount = new BankAccount("Billy", 200);
        BankAccount savingsAccount = new BankAccount("Savings", 500);
        BankAccount holidayAccount = new BankAccount("Holiday", 100);

        // Run the interactive bank menu (choose Billy or Savings once)
        // Full menu logic and comments are in runBankMenu().
        runBankMenu(billyAccount, savingsAccount);
        ArrayList<BankAccount> allAccounts = new ArrayList<>();

        /* After the menu, show a summary of all accounts using an array
        projects.BankAccount[] allAccounts = { billyAccount, savingsAccount, holidayAccount }; */


        // Add each account to the list.
        allAccounts.add(billyAccount);
        allAccounts.add(savingsAccount);
        allAccounts.add(holidayAccount);

        //Apply 1% interest to every account in the arraylist
        for (int i = 0; i <  allAccounts.size(); i++) {
            BankAccount account = allAccounts.get(i);
            account.applyInterest(0.01);
        }

        // Loop through the list and print each statement.
        // size() tells us how many items are in the list.
        System.out.println("=== Summary of all accounts (ArrayList) ===");
        for (int i = 0; i < allAccounts.size(); i++) {
            BankAccount account = allAccounts.get(i);  // get the account at position i
            account.printStatement();
            System.out.println("---------------");

        /* Apply 1% interest to every account for a normal array not arraylist
        for (int i = 0; i < allAccounts.length; i++) {
            allAccounts[i].applyInterest(0.01);
        }*/

        /* Loop through the array and print each statement
        System.out.println("=== Summary of all accounts ===");
        for (int i = 0; i < allAccounts.length; i++) {
            allAccounts[i].printStatement();
            System.out.println("---------------"); */
        }
    }

    // Helper method that contains the bank menu logic.
// Takes the two accounts and a Scanner is created inside the method.
    public static void runBankMenu(BankAccount billyAccount, BankAccount savingsAccount) {

        Scanner scanner = new Scanner(System.in); // Create a Scanner object called 'scanner'
        System.out.println("Welcome to the Bank demo!");
        System.out.println("Type account name (Billy or Savings): ");

        String accountName = scanner.next(); // Variable for account choice. next() accepts one word, nextLine() accepts multiple
        BankAccount selectedAccount;
        // equalsIgnoreCase lets “billy”, “BILLY”, etc all work.

        // Use scanner to read an int that the user types.
        // nextInt() waits for the user to type a whole number and press Enter.
        int choice; // This will store the users menu choice

        // Ask the user what they want to do.
        // A do-while loop so the menu keeps showing until the user chooses Exit
        // A do-while loop runs the code once, then checks the condition.
        // It keeps repeating as long as the condition is true.
        do {
            if (accountName.equalsIgnoreCase("Billy")) {
                selectedAccount = billyAccount;
            } else if (accountName.equalsIgnoreCase("Savings")) {
                selectedAccount = savingsAccount;
            } else {
                System.out.println("Unknown account name. Using Billy by default.");
                selectedAccount = billyAccount;
            }

            System.out.println("------ Simple Bank Menu ------");
            System.out.println("1. Show " + selectedAccount.getAccountHolder() + " account");
            System.out.println("2. Deposit into " + selectedAccount.getAccountHolder());
            System.out.println("3. Withdraw from " + selectedAccount.getAccountHolder());
            System.out.println("4 Exit");
            System.out.print("Choose an option (1-4): ");

            // Read a whole number from the user for the menu choice
            choice = scanner.nextInt();

            // For now we just print what they chose.
            System.out.println("You chose option: " + choice);

            // Decide what to do based on the user's choice.
            // A switch statement chooses which block of code to run
            // based on the value of a variable (like a menu choice).
            // It’s cleaner than writing lots of if / else if lines.
            switch (choice) {
                case 1:
                    // Call selectedAccount's printStatement method to show details.
                    selectedAccount.printStatement();
                    break;

                case 2:
                    // Ask the user how much they want to deposit.
                    System.out.print("Enter deposit amount: ");
                    // Read an int from the keyboard and store it in depositAmount.
                    int depositAmount = scanner.nextInt();
                    // Call selectedAccount's deposit method with the amount the user typed.
                    selectedAccount.deposit(depositAmount);
                    break;

                case 3:
                    // Ask the user how much they want to withdraw.
                    System.out.print("Enter withdrawal amount: ");
                    // Read an int from the keyboard and store it in withdrawAmount.
                    int withdrawAmount = scanner.nextInt();
                    // Call selectedAccount's withdraw method.
                    // Your projects.BankAccount class will:
                    // - Allow the withdrawal if amount > 0 and <= balance,
                    // - Otherwise increase failedWithdrawals and print a warning.
                    selectedAccount.withdraw(withdrawAmount);
                    break;

                case 4:
                    // Option 4: user wants to exit the program.
                    System.out.println("Goodbye!");
                    break;

                default:
                    // Any other number is not valid; show an error message.
                    System.out.println("Invalid choice, please pick 1, 2, 3 or 4.");
            }

            System.out.println(); // Print a blank line for readability.

        } while (choice != 4);

        // When you are completely finished with input,
        // close the scanner to free the resource.
       // scanner.close();
    }

    //prime number checker
    public static void runPrimeChecker(){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a number to check if it's prime: ");
        int number = scanner.nextInt();

        if(PrimeNumberChecker.isPrime(number)) {
            System.out.println(number + " is prime");
        } else {
            System.out.println(number + " is not prime");
        }

        //System.out.println(projects.PrimeNumberChecker.isPrime(number));

    }

    // Method that adds two ints and returns the sum
    public static int add(int a, int b) { // add() = reusable block: takes two ints as input, gives back their sum
        int result = a + b;
        return result;
    }

    // Takes a BMI value and returns the category as text
    public static String getBmiCategory(double bmi) { // getBmiCategory() = business rule: maps numeric BMI to a text category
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

    // Takes an age and returns a UK legal status message
    public static String getAgeStatus(int age) {
        if (age >= 18) {
            return "You are legally an adult in the UK.";
        } else if (age >= 16) {
            return "You are 16 or 17 - almost there!";
        } else {
            return "You are under 16.";
        }
    }

    // Calculates final balance from arrays of deposits and withdrawals
    public static int calculateBalance(int[] deposits, int[] withdrawals) {
        // calculateBalance() = pure function: takes deposit/withdrawal arrays, returns final balance
        int balance = 0;

        // Apply each deposit
        for (int i = 0; i < deposits.length; i++) {
            balance += deposits[i];
        }

        // Apply each withdrawal
        for (int i = 0; i < withdrawals.length; i++) {
            balance -= withdrawals[i];
        }

        return balance;
    }

}//End of class
