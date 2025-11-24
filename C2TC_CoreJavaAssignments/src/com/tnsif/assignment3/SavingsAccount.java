package com.tnsif.assignment3;

public class SavingsAccount extends Account{
	 public SavingsAccount(String accountNumber, double balance) {
	        super(accountNumber, balance);
	    }

	    @Override
	    public void deposit(double amount) {
	        balance += amount;
	        System.out.println("Savings Deposit Successful: " + amount);
	    }

	    @Override
	    public void withdraw(double amount) {
	        if (amount <= balance) {
	            balance -= amount;
	            System.out.println("Savings Withdrawal Successful: " + amount);
	        } else {
	            System.out.println("Insufficient Balance in Savings Account!");
	        }
	    }

	    @Override
	    public double getBalance() {
	        return balance;
	    }
}
