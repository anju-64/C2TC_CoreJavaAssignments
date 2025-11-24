package com.tnsif.assignment3;

public class Transaction {
	 private final double transactionFee = 10.0; // fixed fee

	    public final void performTransaction(Account acc, String type, double amount) {

	        System.out.println("\n--- Transaction Started ---");

	        if (type.equalsIgnoreCase("deposit")) {
	            acc.deposit(amount);
	        } else if (type.equalsIgnoreCase("withdraw")) {
	            acc.withdraw(amount);
	        } else {
	            System.out.println("Invalid Transaction Type!");
	            return;
	        }

	        System.out.println("Transaction Fee Applied: " + transactionFee);
	        System.out.println("--- Transaction Completed ---\n");
	    }

	    public double getTransactionFee() {
	        return transactionFee;
	    }

		public void performTransaction(SavingsAccount sa, String type, int amount) {
			
		}
}
