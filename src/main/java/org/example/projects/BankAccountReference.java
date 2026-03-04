package org.example.projects;

// This class is a blueprint for a simple bank account object used in reference examples.
public class BankAccountReference {

    // Fields (member variables) – each account object has its own copy of these.
    private String accountHolder;  // Name of the person or account
    private int balance;           // Current balance in whole pounds
    private int failedWithdrawals; // How many times a withdrawal was denied

    // Constructor: runs when you say "new projects.BankAccountReference(...)"
    // Parameters (accountHolder, openingBalance) come in from the outside.
    public BankAccountReference(String accountHolder, int openingBalance) {
        // "this.accountHolder" refers to the field above.
        // "accountHolder" (no this.) is the parameter.
        this.accountHolder = accountHolder;
        this.balance = openingBalance;
        this.failedWithdrawals = 0;  // start at zero
    }

    // Deposit method: add money if the amount is positive.
    public void deposit(int amount) {
        if (amount > 0) {
            balance = balance + amount;
        } else {
            System.out.println("Deposit must be positive.");
        }
    }

    // Withdraw method: only allow sensible withdrawals.
    public void withdraw(int amount) {
        // Valid only if > 0 and not more than balance.
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
        } else {
            // Any silly or too-big amount is treated as a failed attempt.
            failedWithdrawals = failedWithdrawals + 1;
            System.out.println("Withdrawal denied for " + accountHolder +
                    " (amount: £" + amount + ", balance: £" + balance + ")");
        }
    }

    // Print a simple statement for this account.
    public void printStatement() {
        System.out.println("Account holder: " + accountHolder);
        System.out.println("Current balance: £" + balance);
        System.out.println("Failed withdrawals: " + failedWithdrawals);
    }

    // Getter so other classes can read the account holder name if needed.
    public String getAccountHolder() {
        return accountHolder;
    }
}