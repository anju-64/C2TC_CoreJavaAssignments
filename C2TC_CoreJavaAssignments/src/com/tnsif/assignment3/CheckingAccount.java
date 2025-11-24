package com.tnsif.assignment3;

public class CheckingAccount extends Account{
	public CheckingAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Checking Deposit Successful: " + amount);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Checking Withdrawal Successful: " + amount);
        } else {
            System.out.println("Insufficient Balance in Checking Account!");
        }
    }

    @Override
    public double getBalance() {
        return balance;
    }
}
