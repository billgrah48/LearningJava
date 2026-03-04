package org.example.demos;

import java.util.Scanner;

public class Mortgage {
    
    public static void main(String[] args) {
        
        // Create a Scanner object to read input from the user
        Scanner keyboard = new Scanner(System.in);
        double loan = 0;
        double interestRate = 0;
        double monthlyPayment = 0;
        double balance = 0;
        //int compoundPeriod = 0;
        int term;

        // Prompt the user to enter the loan amount
        System.out.printf("Enter the loan amount: ");
        loan = keyboard.nextDouble();
        
        // Prompt the user to enter the interest rate on the loan
        System.out.printf("Enter the interest rate on the loan: ");
        interestRate = keyboard.nextDouble();
        
        // Prompt the user to enter the term (years) for the loan payment
        System.out.printf("Enter the term(years) for the loan payment: ");
        term = keyboard.nextInt();
        
        System.out.printf("\n================================================================\n");
        keyboard.close();  // Close the Scanner object to prevent resource leaks

        // Calculate the monthly payment using the getMonthlyPayment method
        monthlyPayment = getMonthlyPayment(loan, interestRate, term);
        // Calculate the balance owed to the bank in negative format
        balance = -(monthlyPayment * (term * 12));
        // Print the amount owed to the bank
        System.out.format("%-30s£%-+10.2f%n", "Amount owed to bank:", balance);
        // Print the minimum monthly payment
        System.out.format("%-30s£%-10.2f%n", "Minimum monthly payment:", monthlyPayment);
    }

    /**
     * Calculate the monthly payment of a loan.
     * 
     * @param loan Amount borrowed
     * @param interestRate Interest rate on the loan
     * @param term Repayment term in years 
     * @return The monthly payment of a loan given interest rate, amount and term 
     */
    public static double getMonthlyPayment(double loan, double interestRate, double term) {
        // Calculate the monthly interest rate
        double rate = (interestRate / 100) / 12;
        double base = (rate + 1);
        double months = term * 12;
        double result = 0;
        // Calculate the monthly payment using the formula
        result = loan * (rate * (Math.pow(base, months)) / ((Math.pow(base, months)) - 1)); 
        
        return result;
    }
}