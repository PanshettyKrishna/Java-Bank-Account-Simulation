package bankAccount;

import java.util.ArrayList;

public class Account {
	
	    private String accountHolder;
	    private double balance;
	    private ArrayList<String> transactionHistory;

	    public Account(String accountHolder, double initialBalance) {
	        this.accountHolder = accountHolder;
	        this.balance = initialBalance;
	        this.transactionHistory = new ArrayList<>();
	        transactionHistory.add("Account created with balance: " + initialBalance);
	    }

	    public void deposit(double amount) {
	        if (amount <= 0) {
	            System.out.println("Deposit amount must be positive.");
	            return;
	        }
	        balance += amount;
	        transactionHistory.add("Deposited: " + amount);
	        System.out.println("Deposited successfully! Current Balance: " + balance);
	    }

	    public void withdraw(double amount) {
	        if (amount <= 0) {
	            System.out.println("Withdrawal amount must be positive.");
	            return;
	        }
	        if (amount > balance) {
	            System.out.println("Insufficient balance. Withdrawal failed.");
	            return;
	        }
	        balance -= amount;
	        transactionHistory.add("Withdrawn: " + amount);
	        System.out.println("Withdrawn successfully! Current Balance: " + balance);
	    }

	    public void showBalance() {
	        System.out.println("Current Balance: " + balance);
	    }

	    public void showTransactions() {
	        System.out.println("\n--- Transaction History ---");
	        for (String transaction : transactionHistory) {
	            System.out.println(transaction);
	        }
	    }

}
