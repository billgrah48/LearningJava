package org.example.projects;

public class BankAccount { // public class = blueprint for projects.BankAccount objects, visible to other classes
/*projects.BankAccount is an encapsulated domain object with private state (accountHolder, balance) and public behaviours (deposit,
withdraw, printStatement, getBalance), initialised via a constructor that uses this to assign parameters to fields.*/

    //Fields
    private String accountHolder; // name of the person private – encapsulation. Only code inside this class can access these fields directly.
    private int balance;          // balance in £ whole number
    private int failedWithdrawals;  // how many times a withdrawal was denied

    //Constructor - runs when you create a new projects.BankAccount: no return type because its job is to build the object, not return a separate value.
    public BankAccount(String accountHolder, int openingBalance) {
        this.accountHolder = accountHolder; // Set this object’s accountHolder field to the value of the parameter called accountHolder
        this.balance = openingBalance; // 'this' means "the current object"
    }
    // Behaviour: deposit money
    public void deposit(int amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    // Behaviour: withdraw money (no overdraft allowed)
    public void withdraw(int amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        } else {
            failedWithdrawals++;
            System.out.println("Withdrawal denied for " + accountHolder +
                    " (amount: £" + amount + ", balance: £" + balance + ")");
        }
    }

    // Applies interest at the given rate (for example 0.01 = 1%).
    public void applyInterest(double rate) {
        // Calculate how much interest to add based on current balance.
        int interest = (int) (balance * rate);  // cast to int to keep whole pounds
        balance = balance + interest;           // add interest to the balance

        System.out.println("Interest applied to " + accountHolder +
                ": £" + interest + " (new balance: £" + balance + ")");
    }

    // Behaviour: print a simple statement
    public void printStatement() {
        System.out.println("Account holder: " + accountHolder);
        System.out.println("Current balance: £" + balance);
        System.out.println("Failed withdrawals: " + failedWithdrawals);
    }

    // Getter - read‑only access to balance
    public int getBalance() {
        return balance;
    }
    // Getter - read-only access to the failed withdrawals
    public int getFailedWithdrawals() {
        return failedWithdrawals;
    }
    //Getter - read-only access to account holder name

    public String getAccountHolder() {
        return accountHolder;
    }
}
