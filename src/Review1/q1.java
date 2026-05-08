package Review1;

import java.util.*;

interface ILoanable {
    void applyForLoan();
    void calculateLoanEligibility();
}

abstract class BankAccount {

    protected String accountNumber;
    protected String holderName;
    protected double balance;

    // Constructor
    BankAccount(String accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    // Deposit Method
    public void deposit(double amount) {

        if(amount > 0) {
            balance += amount;
            System.out.println("Deposited Amount = " + amount);
            System.out.println("Balance after deposit = " + balance);
        }
        else {
            System.out.println("Invalid deposit amount");
        }
    }

    // Withdraw Method
    public void withdraw(double amount) {

        if(amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn Amount = " + amount);
            System.out.println("Balance after withdrawal = " + balance);
        }
        else {
            System.out.println("Insufficient Balance");
        }
    }

    // Display Details
    public void displayAccountDetails() {

        System.out.println("\nAccount Number : " + accountNumber);
        System.out.println("Holder Name   : " + holderName);
        System.out.println("Balance       : " + balance);
    }

    // Abstract Method
    abstract void calculateInterest();
}

// Savings Account Class
class SavingsAccount extends BankAccount implements ILoanable {

    SavingsAccount(String accountNumber, String holderName, double balance) {
        super(accountNumber, holderName, balance);
    }

    @Override
    void calculateInterest() {

        double interest = balance * 0.05;
        System.out.println("Savings Account Interest = " + interest);
    }

    @Override
    public void applyForLoan() {

        System.out.println("Loan Applied in Savings Account");
    }

    @Override
    public void calculateLoanEligibility() {

        System.out.println("Savings Loan Eligibility = " + (balance * 5));
    }
}

// Current Account Class
class CurrentAccount extends BankAccount implements ILoanable {

    CurrentAccount(String accountNumber, String holderName, double balance) {
        super(accountNumber, holderName, balance);
    }

    @Override
    void calculateInterest() {

        double interest = balance * 0.02;
        System.out.println("Current Account Interest = " + interest);
    }

    @Override
    public void applyForLoan() {

        System.out.println("Loan Applied in Current Account");
    }

    @Override
    public void calculateLoanEligibility() {

        System.out.println("Current Loan Eligibility = " + (balance * 10));
    }
}

// Main Class
public class q1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Savings Account
        SavingsAccount s1 =
                new SavingsAccount("S101", "Diya", 100000);

        // Current Account
        CurrentAccount c1 =
                new CurrentAccount("C201", "Rahul", 50000);

        System.out.println("===== SAVINGS ACCOUNT =====");

        s1.displayAccountDetails();

        System.out.print("\nEnter amount to deposit in Savings: ");
        double depositAmount = sc.nextDouble();
        s1.deposit(depositAmount);

        System.out.print("\nEnter amount to withdraw from Savings: ");
        double withdrawAmount = sc.nextDouble();
        s1.withdraw(withdrawAmount);

        s1.calculateInterest();
        s1.applyForLoan();
        s1.calculateLoanEligibility();

        System.out.println("\n==============================");

        System.out.println("\n===== CURRENT ACCOUNT =====");

        c1.displayAccountDetails();

        System.out.print("\nEnter amount to deposit in Current: ");
        depositAmount = sc.nextDouble();
        c1.deposit(depositAmount);

        System.out.print("\nEnter amount to withdraw from Current: ");
        withdrawAmount = sc.nextDouble();
        c1.withdraw(withdrawAmount);

        c1.calculateInterest();
        c1.applyForLoan();
        c1.calculateLoanEligibility();

        sc.close();
    }
}



//import java.util.*;
//
//interface ILoanable {
//    void applyForLoan();
//    void calculateLoanEligibility();
//}
//
//abstract class BankAccount {
//    String accountNumber;
//    String holderName;
//    double balance;
//
//    public void deposit(double amount) {
//        balance = balance + amount;
//        System.out.println("Balance after deposit = " + balance);
//    }
//
//    public void withdraw(double amount) {
//        balance = balance - amount;
//        System.out.println("Balance after withdraw = " + balance);
//    }
//
//    abstract void calculateInterest();
//}
//
//class SavingsAccount extends BankAccount implements ILoanable {
//
//    void calculateInterest() {
//        double interest = balance * 0.10;
//        System.out.println("Savings Interest = " + interest);
//    }
//
//    public void applyForLoan() {
//        System.out.println("Loan Applied in Savings Account");
//    }
//
//    public void calculateLoanEligibility() {
//        System.out.println("Loan Eligibility = " + (balance * 5));
//    }
//}
//
//class CurrentAccount extends BankAccount implements ILoanable {
//
//    void calculateInterest() {
//        double interest = balance * 0.10;
//        System.out.println("Current Interest = " + interest);
//    }
//
//    public void applyForLoan() {
//        System.out.println("Loan Applied in Current Account");
//    }
//
//    public void calculateLoanEligibility() {
//        System.out.println("Loan Eligibility = " + (balance * 10));
//    }
//}
//
//public class Banking {
//    public static void main(String[] args) {
//
//        Scanner sc = new Scanner(System.in);
//
//        double money = sc.nextDouble();
//
//        SavingsAccount b1 = new SavingsAccount();
//
//        b1.accountNumber = "260735";
//        b1.holderName = "Diya";
//        b1.balance = 100000;
//
//        b1.deposit(money);
//        b1.withdraw(money);
//        b1.calculateInterest();
//        b1.applyForLoan();
//        b1.calculateLoanEligibility();
//    }
//}
