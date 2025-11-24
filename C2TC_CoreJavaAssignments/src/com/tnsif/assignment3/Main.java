package com.tnsif.assignment3;

public class Main {
	 public static void main(String[] args) {

	        // Create Bank objects (counts accounts)
	        new Bank();
	        new Bank();

	        SavingsAccount sa = new SavingsAccount("SA1001", 5000);
	        CheckingAccount ca = new CheckingAccount("CA2001", 8000);

	        Transaction t = new Transaction();

	        System.out.println("Total Accounts Created: " + Bank.getTotalAccounts());

	        // Transactions
	        t.performTransaction(sa, "deposit", 1000);
	        sa.displayAccountInfo();

	        t.performTransaction(ca, "withdraw", 2000);
	        ca.displayAccountInfo();
	    }
}
